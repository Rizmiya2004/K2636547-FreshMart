public class K2636547OutForDeliveryState implements K2636547OrderState {
    @Override public String name() { return "Out for Delivery"; }
    @Override public void deliver(K2636547Order order) { order.changeState(new K2636547DeliveredState()); }
}
