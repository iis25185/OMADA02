import java.util.ArrayList;
import java.util.List;

public class Order {

	private String orderId;
    private Customer customer;
    private Employee employee;
    private String documentType; // "Τιμολόγιο" ή "Απόδειξη"
    private List<OrderLine> items;

    public Order(String orderId, Customer customer, Employee employee) {
        this.orderId = orderId;
        this.customer = customer;
        this.employee = employee;
        this.items = new ArrayList<>();
        
        // Αυτόματος καθορισμός παραστατικού βάσει τύπου πελάτη
        if (customer.getCustomerType().equalsIgnoreCase("Pharmacy")) {
            this.documentType = "Τιμολόγιο";
        } else {
            this.documentType = "Απόδειξη";
        }
        System.out.println("Object " + orderId + " has been created.");
    }

    public String getOrderId() { return orderId; }
    public List<OrderLine> getItems() { return items; }

    public void addProduct(Product product, int quantity) {
        items.add(new OrderLine(product, quantity));
        // Μείωση του διαθέσιμου αποθέματος του προϊόντος
        product.reduceStock(quantity);
    }

    public void printData() {
        System.out.println("----------------------------------------");
        System.out.println("Κωδικός Παραγγελίας: " + orderId);
        System.out.println("ΑΦΜ Πελάτη: " + customer.getAfm());
        System.out.println("Τύπος Παραστατικού: " + documentType);
        System.out.println("Υπάλληλος Καταχώρισης: " + employee.getFullName());
        System.out.println("Περιεχόμενα Παραγγελίας:");
        for (OrderLine line : items) {
            System.out.println("  - Προϊόν: " + line.getProduct().getName() + " | Ποσότητα: " + line.getQuantity());
        }
    }
}
