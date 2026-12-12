import java.math.BigDecimal;
import java.time.Clock;

/** Starts the application with sample data. */
public class K2636547Main {
    public static void main(String[] args) {
        K2636547FreshMartService service = new K2636547FreshMartService(Clock.systemDefaultZone());
        add(service, "V001", "Carrot 1kg", 0, "450", 50);
        add(service, "V002", "Leeks 1kg", 0, "380", 3);
        add(service, "F001", "Banana 1kg", 1, "320", 40);
        add(service, "D001", "Fresh Milk 1L", 2, "520", 60);
        add(service, "D002", "Butter 200g", 2, "980", 0);
        add(service, "H001", "Detergent 2kg", 3, "1850", 30);
        service.register(new K2636547Customer("200012345678", "Demo Customer", "0771234567",
                "10 Sample Road, Colombo", "demo@example.com"));
        new K2636547ConsoleUI(service).run();
    }

    private static void add(K2636547FreshMartService service, String id, String name, int category,
                            String price, int quantity) {
        service.getInventory().add(new K2636547Product(id, name, service.getCategories().get(category),
                new BigDecimal(price), quantity));
    }
}
