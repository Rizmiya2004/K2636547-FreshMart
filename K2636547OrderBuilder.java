import java.time.LocalDate;

/** Builder: the steps needed to construct a delivery order. */
public interface K2636547OrderBuilder {
    K2636547OrderBuilder forCustomer(K2636547Customer customer);
    K2636547OrderBuilder addProduct(K2636547Product product, int quantity);
    K2636547OrderBuilder deliverOn(LocalDate date);
    K2636547OrderBuilder inSlot(K2636547TimeSlot slot);
    K2636547OrderBuilder withInitialState(K2636547OrderState state);
    K2636547Order build(String orderId);
}
