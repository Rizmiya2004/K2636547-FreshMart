/** Builds the bill in layers and formats the invoice. */
public class K2636547Invoice {
    private final K2636547Order order;
    private final K2636547Bill productTotalBill;
    private final K2636547Bill discountedBill;
    private final K2636547Bill deliveryBill;
    private final K2636547Bill bill;

    public K2636547Invoice(K2636547Order order) {
        this.order = order;
        this.productTotalBill = new K2636547ProductTotalBill(order.getLines());
        this.discountedBill = new K2636547DiscountDecorator(productTotalBill);
        this.deliveryBill = new K2636547DeliveryFeeDecorator(discountedBill);
        this.bill = new K2636547TaxDecorator(deliveryBill);
    }

    public K2636547Bill getBill() { return bill; }
    public java.math.BigDecimal getProductTotal() { return productTotalBill.amount(); }
    public java.math.BigDecimal getDiscount() { return productTotalBill.amount().subtract(discountedBill.amount()); }
    public java.math.BigDecimal getDeliveryFee() { return deliveryBill.amount().subtract(discountedBill.amount()); }
    public java.math.BigDecimal getTax() { return bill.amount().subtract(deliveryBill.amount()); }
    public java.math.BigDecimal getFinalAmount() { return bill.amount(); }

    public String print() {
        K2636547Customer c = order.getCustomer();
        StringBuilder out = new StringBuilder();
        String rule = "-".repeat(95) + "\n";
        out.append(rule).append("FRESHMART INVOICE   Order ").append(order.getId())
           .append("   Status: ").append(order.getStatus()).append('\n').append(rule);
        out.append("Customer : ").append(c.getFullName()).append(" (NIC ").append(c.getNic()).append(")\n");
        out.append("Contact  : ").append(c.getContactNumber()).append("   ").append(c.getEmail()).append('\n');
        out.append("Address  : ").append(c.getAddress()).append('\n');
        out.append("Delivery : ").append(order.getDeliveryDate()).append(", ").append(order.getTimeSlot()).append('\n');
        out.append(rule);
        String row = "%-6s %-20s %-21s %16s %5s %20s%n";
        out.append(String.format(row, "ID", "Name", "Category", "Unit price", "Qty", "Line total"));
        for (K2636547OrderLine line : order.getLines()) {
            out.append(String.format(row, line.getProductId(), line.getProductName(), line.getCategory(),
                    K2636547Money.format(line.getUnitPrice()), line.getQuantity(), K2636547Money.format(line.getLineTotal())));
        }
        out.append(rule);
        bill.breakdown().forEach(text -> out.append(text).append('\n'));
        out.append(String.format("%-16s %18s%n", "AMOUNT PAYABLE", K2636547Money.format(bill.amount())));
        return out.append(rule).toString();
    }
}
