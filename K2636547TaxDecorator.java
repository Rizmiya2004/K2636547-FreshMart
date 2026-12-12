import java.math.BigDecimal;

/** Assumption: tax applies to each product's value after discount, not to the delivery fee. */
public class K2636547TaxDecorator extends K2636547BillDecorator {
    public K2636547TaxDecorator(K2636547Bill inner) { super(inner); }

    @Override protected String label() { return "Tax"; }

    @Override
    protected BigDecimal adjustment() {
        BigDecimal total = new K2636547ProductTotalBill(lines()).amount();
        BigDecimal tax = BigDecimal.ZERO;
        for (K2636547OrderLine line : lines()) {
            BigDecimal taxable = line.getLineTotal().subtract(K2636547DiscountDecorator.discountFor(line, total));
            tax = tax.add(taxable.multiply(line.getCategory().getPricing().taxRate()));
        }
        return K2636547Money.round(tax);
    }
}
