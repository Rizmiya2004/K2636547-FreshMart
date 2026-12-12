import java.math.BigDecimal;

/** Category discount, only when the product total is over LKR 10,000. */
public class K2636547DiscountDecorator extends K2636547BillDecorator {
    public static final BigDecimal THRESHOLD = new BigDecimal("10000");

    public K2636547DiscountDecorator(K2636547Bill inner) { super(inner); }

    /** The discount on one line, given the order's product total. */
    static BigDecimal discountFor(K2636547OrderLine line, BigDecimal productTotal) {
        if (productTotal.compareTo(THRESHOLD) <= 0) {
            return BigDecimal.ZERO;
        }
        return line.getLineTotal().multiply(line.getCategory().getPricing().discountRate());
    }

    @Override protected String label() { return "Discount"; }

    @Override
    protected BigDecimal adjustment() {
        BigDecimal total = new K2636547ProductTotalBill(lines()).amount();
        return K2636547Money.round(lines().stream()
                .map(line -> discountFor(line, total))
                .reduce(BigDecimal.ZERO, BigDecimal::add)).negate();
    }
}
