/** State: each concrete state allows only its own transitions. Everything else is refused. */
public interface K2636547OrderState {
    String name();

    default void dispatch(K2636547Order order) { refuse("be dispatched"); }
    default void deliver(K2636547Order order)  { refuse("be delivered"); }
    default void cancel(K2636547Order order)   { refuse("be cancelled"); }

    private void refuse(String action) {
        throw new IllegalStateException("An order that is " + name() + " cannot " + action + ".");
    }
}
