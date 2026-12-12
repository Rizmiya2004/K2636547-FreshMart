import java.time.Clock;
import java.util.*;
import java.util.stream.Collectors;

/** Application logic, kept separate from the user interface. */
public class K2636547FreshMartService {
    private final Clock clock;
    private final K2636547Inventory inventory = new K2636547Inventory();
    private final Map<String, K2636547Category> categories = new LinkedHashMap<>();
    private final Map<String, K2636547Customer> customers = new HashMap<>();
    private final Map<String, K2636547Order> orders = new LinkedHashMap<>();
    private int nextOrderNumber = 1;

    public K2636547FreshMartService(Clock clock) {
        this.clock = clock;
        addCategory(new K2636547Category("Vegetables", new K2636547VegetablePricingStrategy()));
        addCategory(new K2636547Category("Fruits", new K2636547FruitPricingStrategy()));
        addCategory(new K2636547Category("Dairy", new K2636547DairyPricingStrategy()));
        addCategory(new K2636547Category("Household Essentials", new K2636547HouseholdPricingStrategy()));
    }

    public final void addCategory(K2636547Category category) { categories.put(category.getName(), category); }
    public List<K2636547Category> getCategories() { return new ArrayList<>(categories.values()); }
    public K2636547Inventory getInventory() { return inventory; }

    public void register(K2636547Customer customer) {
        if (customers.putIfAbsent(customer.getNic(), customer) != null) {
            throw new IllegalArgumentException("A customer with this NIC is already registered.");
        }
    }

    public K2636547Customer findCustomer(String nic) {
        K2636547Customer customer = customers.get(nic.trim().toUpperCase());
        if (customer == null) {
            throw new IllegalArgumentException("No customer is registered with that NIC.");
        }
        return customer;
    }

    public K2636547OrderBuilder newOrder(K2636547Customer customer) {
        return new K2636547DeliveryOrderBuilder(clock)
                .forCustomer(customer)
                .withInitialState(new K2636547PlacedState());
    }

    /** Validates, stores the order, reserves the stock and notifies the customer. */
    public K2636547Order placeOrder(K2636547OrderBuilder builder) {
        K2636547Order order = builder.build(String.format("ORD%04d", nextOrderNumber));
        nextOrderNumber++;
        for (K2636547OrderLine line : order.getLines()) {
            K2636547Product product = inventory.get(line.getProductId());
            product.setQuantity(product.getQuantity() - line.getQuantity());
        }
        orders.put(order.getId(), order);
        order.notifyObservers();
        return order;
    }

    public List<K2636547Order> history(K2636547Customer customer) {
        return orders.values().stream()
                .filter(o -> o.getCustomer() == customer)
                .collect(Collectors.toList());
    }

    public List<K2636547Order> allOrders() { return new ArrayList<>(orders.values()); }

    public K2636547Order findOrder(String id) {
        K2636547Order order = orders.get(id.trim().toUpperCase());
        if (order == null) {
            throw new IllegalArgumentException("No order with ID " + id + ".");
        }
        return order;
    }

    /** A customer may cancel only their own order. The stock is returned. */
    public void cancelOrder(K2636547Customer customer, String orderId) {
        K2636547Order order = findOrder(orderId);
        if (order.getCustomer() != customer) {
            throw new IllegalArgumentException("That order belongs to another customer.");
        }
        order.cancel();
        for (K2636547OrderLine line : order.getLines()) {
            inventory.findById(line.getProductId())
                    .ifPresent(p -> p.setQuantity(p.getQuantity() + line.getQuantity()));
        }
    }
}
