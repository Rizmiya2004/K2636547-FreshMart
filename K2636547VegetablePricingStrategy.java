import java.math.BigDecimal;

/** Concrete strategy for Vegetables. */
public class K2636547VegetablePricingStrategy implements K2636547PricingStrategy {
    @Override public BigDecimal deliveryFee()       { return new BigDecimal("300"); }
    @Override public BigDecimal minimumOrderValue() { return new BigDecimal("2000"); }
    @Override public BigDecimal discountRate()      { return new BigDecimal("0.05"); }
    @Override public BigDecimal taxRate()           { return new BigDecimal("0.05"); }
}
