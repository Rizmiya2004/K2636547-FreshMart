import java.math.BigDecimal;
import java.math.RoundingMode;

/** Rounding and display of LKR amounts. */
public final class K2636547Money {
    private K2636547Money() { }

    public static BigDecimal round(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_UP);
    }

    public static String format(BigDecimal value) {
        return String.format("LKR %,.2f", round(value));
    }
}
