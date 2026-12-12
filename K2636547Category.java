/** A product category and the pricing strategy that applies to it. */
public class K2636547Category {
    private final String name;
    private final K2636547PricingStrategy pricing;

    public K2636547Category(String name, K2636547PricingStrategy pricing) {
        this.name = name;
        this.pricing = pricing;
    }

    public java.math.BigDecimal getDeliveryFee() { return pricing.deliveryFee(); }
    public java.math.BigDecimal getMinimumOrderValue() { return pricing.minimumOrderValue(); }
    public java.math.BigDecimal getDiscountRate() { return pricing.discountRate(); }
    public java.math.BigDecimal getTaxRate() { return pricing.taxRate(); }
    public String getName() { return name; }
    public K2636547PricingStrategy getPricing() { return pricing; }

    @Override
    public String toString() { return name; }
}
