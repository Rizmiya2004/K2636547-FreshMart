import java.math.BigDecimal;

/** Concrete strategy for Fruits. */
public class K2636547FruitPricingStrategy implements K2636547PricingStrategy {
    @Override public BigDecimal deliveryFee()       { return new BigDecimal("350"); }
    @Override public BigDecimal minimumOrderValue() { return new BigDecimal("2500"); }
    @Override public BigDecimal discountRate()      { return new BigDecimal("0.05"); }
    @Override public BigDecimal taxRate()           { return new BigDecimal("0.05"); }
}
