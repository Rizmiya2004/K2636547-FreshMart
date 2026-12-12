import java.math.BigDecimal;

/** Concrete strategy for Household Essentials. */
public class K2636547HouseholdPricingStrategy implements K2636547PricingStrategy {
    @Override public BigDecimal deliveryFee()       { return new BigDecimal("500"); }
    @Override public BigDecimal minimumOrderValue() { return new BigDecimal("4000"); }
    @Override public BigDecimal discountRate()      { return new BigDecimal("0.10"); }
    @Override public BigDecimal taxRate()           { return new BigDecimal("0.10"); }
}
