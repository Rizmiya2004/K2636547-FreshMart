/** Observer: the subject that observers register with. */
public interface K2636547OrderSubject {
    void addObserver(K2636547OrderObserver observer);
    void removeObserver(K2636547OrderObserver observer);
    void notifyObservers();
}
