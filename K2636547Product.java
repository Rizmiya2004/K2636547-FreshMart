import java.math.BigDecimal;

/** A product record held in the inventory. */
public class K2636547Product {
    /** Assumption: 1 to this many units counts as Low Stock. */
    public static final int LOW_STOCK_LIMIT = 5;

    private final String id;
    private String name;
    private K2636547Category category;
    private BigDecimal unitPrice;
    private int quantity;
    private K2636547StockStatus status;

    public K2636547Product(String id, String name, K2636547Category category, BigDecimal unitPrice, int quantity) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Product ID is required.");
        }
        this.id = id.trim().toUpperCase();
        update(name, category, unitPrice);
        setQuantity(quantity);
    }

    public final void update(String name, K2636547Category category, BigDecimal unitPrice) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name is required.");
        }
        if (category == null) {
            throw new IllegalArgumentException("Category is required.");
        }
        if (unitPrice == null || unitPrice.signum() <= 0) {
            throw new IllegalArgumentException("Unit price must be greater than zero.");
        }
        this.name = name.trim();
        this.category = category;
        this.unitPrice = K2636547Money.round(unitPrice);
    }

    /** Changing the quantity recalculates the stock status. */
    public final void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        this.quantity = quantity;
        if (quantity == 0) {
            status = K2636547StockStatus.OUT_OF_STOCK;
        } else if (quantity <= LOW_STOCK_LIMIT) {
            status = K2636547StockStatus.LOW_STOCK;
        } else {
            status = K2636547StockStatus.IN_STOCK;
        }
    }

    /** Manual status change by an administrator. */
    public void setStatus(K2636547StockStatus newStatus) {
        if (quantity == 0 && newStatus != K2636547StockStatus.OUT_OF_STOCK) {
            throw new IllegalArgumentException("A product with no units must stay Out of Stock.");
        }
        this.status = newStatus;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public K2636547Category getCategory() { return category; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
    public K2636547StockStatus getStatus() { return status; }

    @Override
    public String toString() {
        return String.format("%-6s %-20s %-21s %14s  qty %-4d %s",
                id, name, category, K2636547Money.format(unitPrice), quantity, status);
    }
}
