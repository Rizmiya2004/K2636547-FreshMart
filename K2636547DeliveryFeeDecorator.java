import java.math.BigDecimal;

/** Assumption: one delivery per order, charged at the highest fee among its categories. */
public class K2636547DeliveryFeeDecorator extends K2636547BillDecorator {
    public K2636547DeliveryFeeDecorator(K2636547Bill inner) { super(inner); }

    @Override protected String label() { return "Delivery fee"; }

    @Override
    protected BigDecimal adjustment() {
        return K2636547Money.round(lines().stream()
                .map(line -> line.getCategory().getPricing().deliveryFee())
                .reduce(BigDecimal.ZERO, BigDecimal::max));
    }
}
