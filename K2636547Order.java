import java.time.LocalDate;
import java.util.*;

/** A delivery order. It is the subject of the Observer pattern and the context of the State pattern. */
public class K2636547Order implements K2636547OrderSubject {
    private final String id;
    private final K2636547Customer customer;
    private final List<K2636547OrderLine> lines;
    private final LocalDate deliveryDate;
    private final K2636547TimeSlot timeSlot;
    private final List<K2636547OrderObserver> observers = new ArrayList<>();
    private K2636547OrderState state;

    /** Used only by the builder, after validation. */
    K2636547Order(String id, K2636547Customer customer, List<K2636547OrderLine> lines, LocalDate deliveryDate,
           K2636547TimeSlot timeSlot, K2636547OrderState initialState) {
        this.id = id;
        this.customer = customer;
        this.lines = List.copyOf(lines);
        this.deliveryDate = deliveryDate;
        this.timeSlot = timeSlot;
        this.state = initialState;
    }

    @Override
    public void addObserver(K2636547OrderObserver observer) { observers.add(observer); }
    @Override
    public void removeObserver(K2636547OrderObserver observer) { observers.remove(observer); }

    @Override
    public void notifyObservers() {
        for (K2636547OrderObserver observer : observers) {
            observer.onStatusChanged(this, state.name());
        }
    }

    void changeState(K2636547OrderState next) {
        state = next;
        notifyObservers();
    }

    public void dispatch() { state.dispatch(this); }
    public void deliver()  { state.deliver(this); }
    public void cancel()   { state.cancel(this); }

    public String getId() { return id; }
    public K2636547Customer getCustomer() { return customer; }
    public List<K2636547OrderLine> getLines() { return lines; }
    public LocalDate getDeliveryDate() { return deliveryDate; }
    public K2636547TimeSlot getTimeSlot() { return timeSlot; }
    public String getStatus() { return state.name(); }
}
