import java.math.BigDecimal;

/** One product in an order. Copies the details so later product edits do not change old invoices. */
public class K2636547OrderLine {
    private final String productId;
    private final String productName;
    private final K2636547Category category;
    private final BigDecimal unitPrice;
    private final int quantity;

    public K2636547OrderLine(K2636547Product product, int quantity) {
        this.productId = product.getId();
        this.productName = product.getName();
        this.category = product.getCategory();
        this.unitPrice = product.getUnitPrice();
        this.quantity = quantity;
    }

    public BigDecimal getLineTotal() { return unitPrice.multiply(BigDecimal.valueOf(quantity)); }
    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public K2636547Category getCategory() { return category; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
}
