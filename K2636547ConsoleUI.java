import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;

/** Menu-driven command line interface. */
public class K2636547ConsoleUI {
    private final K2636547FreshMartService service;
    private final Scanner in = new Scanner(System.in);

    public K2636547ConsoleUI(K2636547FreshMartService service) { this.service = service; }

    public void run() {
        while (true) {
            System.out.println("\n=== FreshMart ===\n1. Administrator\n2. Register\n3. Customer login\n0. Exit");
            String choice = ask("Choice");
            if (choice.equals("0")) {
                return;
            }
            attempt(() -> {
                switch (choice) {
                    case "1" -> adminMenu();
                    case "2" -> register();
                    case "3" -> customerMenu(service.findCustomer(ask("NIC")));
                    default -> System.out.println("Unknown choice.");
                }
            });
        }
    }

    /** Shows a readable message for any rule that is broken, then returns to the menu. */
    private void attempt(Runnable action) {
        try {
            action.run();
        } catch (NumberFormatException e) {
            System.out.println("! Please enter a valid number.");
        } catch (DateTimeParseException e) {
            System.out.println("! Enter the date as YYYY-MM-DD.");
        } catch (IllegalArgumentException | IllegalStateException | ArithmeticException e) {
            System.out.println("! " + e.getMessage());
        }
    }

    private String ask(String prompt) {
        System.out.print(prompt + ": ");
        if (!in.hasNextLine()) {
            System.exit(0);
        }
        return in.nextLine().trim();
    }

    private int askNumber(String prompt) { return Integer.parseInt(ask(prompt)); }

    private <T> T pick(String title, List<T> options) {
        for (int i = 0; i < options.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + options.get(i));
        }
        int number = askNumber(title + " number");
        if (number < 1 || number > options.size()) {
            throw new IllegalArgumentException("That number is not in the list.");
        }
        return options.get(number - 1);
    }

    private void show(List<K2636547Product> products) {
        if (products.isEmpty()) {
            System.out.println("No products found.");
        }
        products.forEach(System.out::println);
    }

    private void adminMenu() {
        while (true) {
            System.out.println("\n--- Administrator ---\n1. Add product\n2. Update product\n3. Remove product"
                    + "\n4. Update stock quantity\n5. Update stock status\n6. View inventory by category"
                    + "\n7. Dispatch order\n8. Mark order delivered\n0. Back");
            String choice = ask("Choice");
            if (choice.equals("0")) {
                return;
            }
            attempt(() -> admin(choice));
        }
    }

    private void admin(String choice) {
        K2636547Inventory inventory = service.getInventory();
        switch (choice) {
            case "1" -> {
                inventory.add(new K2636547Product(ask("Product ID"), ask("Name"),
                        pick("Category", service.getCategories()),
                        new BigDecimal(ask("Unit price")), askNumber("Quantity")));
                System.out.println("Product added.");
            }
            case "2" -> {
                K2636547Product p = inventory.get(ask("Product ID"));
                System.out.println(p);
                p.update(ask("New name"), pick("Category", service.getCategories()),
                        new BigDecimal(ask("New unit price")));
                System.out.println("Product updated.");
            }
            case "3" -> {
                inventory.remove(ask("Product ID"));
                System.out.println("Product removed.");
            }
            case "4" -> {
                K2636547Product p = inventory.get(ask("Product ID"));
                p.setQuantity(askNumber("New quantity"));
                System.out.println(p);
            }
            case "5" -> {
                K2636547Product p = inventory.get(ask("Product ID"));
                p.setStatus(pick("Status", List.of(K2636547StockStatus.values())));
                System.out.println(p);
            }
            case "6" -> show(inventory.byCategory(pick("Category", service.getCategories())));
            case "7", "8" -> {
                service.allOrders().forEach(o -> System.out.println(o.getId() + "  " + o.getStatus()));
                K2636547Order order = service.findOrder(ask("Order ID"));
                if (choice.equals("7")) {
                    order.dispatch();
                } else {
                    order.deliver();
                }
            }
            default -> System.out.println("Unknown choice.");
        }
    }

    private void register() {
        service.register(new K2636547Customer(ask("NIC"), ask("Full name"), ask("Contact number"),
                ask("Delivery address"), ask("Email address")));
        System.out.println("Registration successful.");
    }

    private void customerMenu(K2636547Customer customer) {
        while (true) {
            System.out.println("\n--- Welcome, " + customer.getFullName() + " ---\n1. Update my account"
                    + "\n2. Browse by category\n3. Search products\n4. Place order\n5. Order history"
                    + "\n6. Cancel order\n7. View invoice\n8. My notifications\n0. Log out");
            String choice = ask("Choice");
            if (choice.equals("0")) {
                return;
            }
            attempt(() -> customerAction(customer, choice));
        }
    }

    private void customerAction(K2636547Customer customer, String choice) {
        K2636547Inventory inventory = service.getInventory();
        switch (choice) {
            case "1" -> {
                customer.update(ask("Full name"), ask("Contact number"),
                        ask("Delivery address"), ask("Email address"));
                System.out.println("Account updated.");
            }
            case "2" -> show(inventory.byCategory(pick("Category", service.getCategories())));
            case "3" -> show(inventory.search(ask("Name or product ID")));
            case "4" -> placeOrder(customer);
            case "5" -> {
                List<K2636547Order> history = service.history(customer);
                if (history.isEmpty()) {
                    System.out.println("You have no orders yet.");
                }
                history.forEach(o -> System.out.println(o.getId() + "  " + o.getDeliveryDate() + "  "
                        + o.getTimeSlot() + "  " + o.getStatus() + "  "
                        + K2636547Money.format(new K2636547Invoice(o).getBill().amount())));
            }
            case "6" -> service.cancelOrder(customer, ask("Order ID"));
            case "7" -> {
                K2636547Order order = service.findOrder(ask("Order ID"));
                if (order.getCustomer() != customer) {
                    throw new IllegalArgumentException("That order belongs to another customer.");
                }
                System.out.println(new K2636547Invoice(order).print());
            }
            case "8" -> customer.getNotifications().forEach(System.out::println);
            default -> System.out.println("Unknown choice.");
        }
    }

    private void placeOrder(K2636547Customer customer) {
        K2636547OrderBuilder builder = service.newOrder(customer);
        while (true) {
            String id = ask("Product ID (blank to finish)");
            if (id.isEmpty()) {
                break;
            }
            attempt(() -> builder.addProduct(service.getInventory().get(id), askNumber("Quantity")));
        }
        builder.deliverOn(LocalDate.parse(ask("Delivery date (YYYY-MM-DD)")))
               .inSlot(pick("Time slot", List.of(K2636547TimeSlot.values())));
        K2636547Order order = service.placeOrder(builder);
        System.out.println(new K2636547Invoice(order).print());
    }
}
