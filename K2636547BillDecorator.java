import java.math.BigDecimal;
import java.util.List;

/** Base decorator: wraps a bill and adds one adjustment to it. */
public abstract class K2636547BillDecorator implements K2636547Bill {
    protected final K2636547Bill inner;

    protected K2636547BillDecorator(K2636547Bill inner) { this.inner = inner; }

    protected abstract String label();

    /** Positive for a charge, negative for a reduction. */
    protected abstract BigDecimal adjustment();

    @Override
    public BigDecimal amount() { return inner.amount().add(adjustment()); }

    @Override
    public List<String> breakdown() {
        List<String> rows = inner.breakdown();
        rows.add(String.format("%-16s %18s", label(), K2636547Money.format(adjustment())));
        return rows;
    }

    @Override
    public List<K2636547OrderLine> lines() { return inner.lines(); }
}
