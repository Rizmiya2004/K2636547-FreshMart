/** Delivery time slots (assumption: three fixed slots per day). */
public enum K2636547TimeSlot {
    MORNING("08:00 - 12:00"), AFTERNOON("12:00 - 16:00"), EVENING("16:00 - 20:00");

    private final String hours;

    K2636547TimeSlot(String hours) { this.hours = hours; }

    @Override
    public String toString() { return hours; }
}
