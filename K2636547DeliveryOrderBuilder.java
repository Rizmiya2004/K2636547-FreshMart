import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.util.*;

/** Concrete builder: assembles an order step by step and checks every order rule before creating it. */
public class K2636547DeliveryOrderBuilder implements K2636547OrderBuilder {
    private final Clock clock;
    private K2636547Customer customer;
    private final Map<K2636547Product, Integer> items = new LinkedHashMap<>();
    private LocalDate deliveryDate;
    private K2636547TimeSlot timeSlot;
    private K2636547OrderState initialState;

    public K2636547DeliveryOrderBuilder(Clock clock) { this.clock = clock; }

    @Override
    public K2636547OrderBuilder forCustomer(K2636547Customer customer) {
        this.customer = customer;
        return this;
    }

    /** Adding the same product twice adds the quantities together. */
    @Override
    public K2636547OrderBuilder addProduct(K2636547Product product, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
        items.merge(product, quantity, Math::addExact);
        return this;
    }

    @Override
    public K2636547OrderBuilder deliverOn(LocalDate date) {
        this.deliveryDate = date;
        return this;
    }

    @Override
    public K2636547OrderBuilder inSlot(K2636547TimeSlot slot) {
        this.timeSlot = slot;
        return this;
    }

    @Override
    public K2636547OrderBuilder withInitialState(K2636547OrderState state) {
        this.initialState = state;
        return this;
    }

    @Override
    public K2636547Order build(String orderId) {
        check(customer != null, "A registered customer is required.");
        check(!items.isEmpty(), "An order must contain at least one product.");
        check(deliveryDate != null, "A delivery date is required.");
        check(timeSlot != null, "A delivery time slot is required.");
        check(initialState instanceof K2636547PlacedState, "A new order must start as Placed.");
        check(deliveryDate.isAfter(LocalDate.now(clock)),
                "The delivery date must be after today. Same-day delivery is not allowed.");

        List<K2636547OrderLine> lines = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;
        BigDecimal minimum = BigDecimal.ZERO;
        for (Map.Entry<K2636547Product, Integer> item : items.entrySet()) {
            K2636547Product product = item.getKey();
            int quantity = item.getValue();
            check(product.getStatus() == K2636547StockStatus.IN_STOCK,
                    product.getName() + " is " + product.getStatus() + " and cannot be ordered.");
            check(quantity <= product.getQuantity(),
                    "Only " + product.getQuantity() + " units of " + product.getName() + " are available.");
            K2636547OrderLine line = new K2636547OrderLine(product, quantity);
            lines.add(line);
            total = total.add(line.getLineTotal());
            minimum = minimum.max(product.getCategory().getPricing().minimumOrderValue());
        }
        check(total.compareTo(minimum) >= 0,
                "The minimum order value for these categories is " + K2636547Money.format(minimum) + ".");

        K2636547Order order = new K2636547Order(orderId, customer, lines, deliveryDate, timeSlot, initialState);
        order.addObserver(customer);
        return order;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new IllegalArgumentException(message);
        }
    }
}
