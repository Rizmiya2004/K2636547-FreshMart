import java.math.BigDecimal;

/** Strategy: the pricing rules of one product category (Table 1). */
public interface K2636547PricingStrategy {
    BigDecimal deliveryFee();
    BigDecimal minimumOrderValue();
    BigDecimal discountRate();
    BigDecimal taxRate();
}
