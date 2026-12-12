/** Availability of a product. */
public enum K2636547StockStatus {
    IN_STOCK("In Stock"), LOW_STOCK("Low Stock"), OUT_OF_STOCK("Out of Stock");

    private final String label;

    K2636547StockStatus(String label) { this.label = label; }

    @Override
    public String toString() { return label; }
}
