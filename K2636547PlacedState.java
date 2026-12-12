/** The only state from which an order can be cancelled. */
public class K2636547PlacedState implements K2636547OrderState {
    @Override public String name() { return "Placed"; }
    @Override public void dispatch(K2636547Order order) { order.changeState(new K2636547OutForDeliveryState()); }
    @Override public void cancel(K2636547Order order)   { order.changeState(new K2636547CancelledState()); }
}
