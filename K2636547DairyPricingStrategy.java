import java.math.BigDecimal;

/** Concrete strategy for Dairy. */
public class K2636547DairyPricingStrategy implements K2636547PricingStrategy {
    @Override public BigDecimal deliveryFee()       { return new BigDecimal("400"); }
    @Override public BigDecimal minimumOrderValue() { return new BigDecimal("3000"); }
    @Override public BigDecimal discountRate()      { return new BigDecimal("0.08"); }
    @Override public BigDecimal taxRate()           { return new BigDecimal("0.08"); }
}
