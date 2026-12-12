/** Observer: told about every change of an order's status. */
public interface K2636547OrderObserver {
    void onStatusChanged(K2636547Order order, String newStatus);
}
