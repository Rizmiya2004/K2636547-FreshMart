import java.math.BigDecimal;
import java.util.*;

/** Concrete component: sum of unit price x quantity. */
public class K2636547ProductTotalBill implements K2636547Bill {
    private final List<K2636547OrderLine> lines;

    public K2636547ProductTotalBill(List<K2636547OrderLine> lines) { this.lines = lines; }

    @Override
    public BigDecimal amount() {
        return K2636547Money.round(lines.stream().map(K2636547OrderLine::getLineTotal).reduce(BigDecimal.ZERO, BigDecimal::add));
    }

    @Override
    public List<String> breakdown() {
        return new ArrayList<>(List.of(String.format("%-16s %18s", "Product total", K2636547Money.format(amount()))));
    }

    @Override
    public List<K2636547OrderLine> lines() { return lines; }
}
