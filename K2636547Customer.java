import java.util.*;

/** A registered customer, who observes their own orders. */
public class K2636547Customer implements K2636547OrderObserver {
    private final String nic;
    private String fullName;
    private String contactNumber;
    private String address;
    private String email;
    private final List<String> notifications = new ArrayList<>();

    public K2636547Customer(String nic, String fullName, String contactNumber, String address, String email) {
        this.nic = require(nic, "\\d{9}[VvXx]|\\d{12}", "NIC must be 12 digits, or 9 digits and V or X.")
                .toUpperCase();
        update(fullName, contactNumber, address, email);
    }

    /** Validates every field before changing any of them. */
    public final void update(String fullName, String contactNumber, String address, String email) {
        String name = require(fullName, ".+", "Full name is required.");
        String phone = require(contactNumber, "0\\d{9}", "Contact number must be 10 digits starting with 0.");
        String home = require(address, ".+", "Delivery address is required.");
        String mail = require(email, "[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+", "Email address is not valid.");
        this.fullName = name;
        this.contactNumber = phone;
        this.address = home;
        this.email = mail;
    }

    private static String require(String value, String pattern, String message) {
        String text = value == null ? "" : value.trim();
        if (!text.matches(pattern)) {
            throw new IllegalArgumentException(message);
        }
        return text;
    }

    @Override
    public void onStatusChanged(K2636547Order order, String newStatus) {
        String message = "Order " + order.getId() + " is now: " + newStatus;
        notifications.add(message);
        System.out.println("  [Notification to " + email + "] " + message);
    }

    public String getNic() { return nic; }
    public String getFullName() { return fullName; }
    public String getContactNumber() { return contactNumber; }
    public String getAddress() { return address; }
    public String getEmail() { return email; }
    public List<String> getNotifications() { return Collections.unmodifiableList(notifications); }
}
