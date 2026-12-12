import java.math.BigDecimal;
import java.util.List;

/** Decorator component: a bill that can be wrapped with further charges. */
public interface K2636547Bill {
    BigDecimal amount();
    List<String> breakdown();
    List<K2636547OrderLine> lines();
}
