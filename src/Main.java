import java.util.ArrayList;
import java.util.List;

public class Main {
public static void main(String[] args) {
        
        // Δημιουργία των 5 απαιτούμενων λιστών/καταλόγων
        List<Product> productCatalog = new ArrayList<>();
        List<Customer> customerCatalog = new ArrayList<>();
        List<Employee> employeeCatalog = new ArrayList<>();
        List<Order> orderCatalog = new ArrayList<>();
        List<SupplierOrder> supplierOrderCatalog = new ArrayList<>();

        System.out.println("=== ΕΝΑΡΞΗ ΑΡΧΙΚΟΠΟΙΗΣΗΣ ΑΝΤΙΚΕΙΜΕΝΩΝ ===");
        
        // 1. Κατασκευή και Αρχικοποίηση 4 Προϊόντων
        Product product1 = new Product("Thermometer", "paramedical", 12.50, 80, 30);
        Product product2 = new Product("Shoes", "paramedical", 35.00, 45, 20);
        Product product3 = new Product("Cream", "cosmetic", 18.00, 25, 40);
        Product product4 = new Product("makeup", "cosmetic", 22.00, 60, 25);
        
        productCatalog.add(product1);
        productCatalog.add(product2);
        productCatalog.add(product3);
        productCatalog.add(product4);

        System.out.println();

        // 2. Κατασκευή και Αρχικοποίηση 3 Πελατών
        Customer customer1 = new Customer("Farmakeio Papadopoulou", "Pharmacy", "099845210", "DOY Kalamarias", "OK");
        Customer customer2 = new Customer("Farmakeio Nikolaidis", "Pharmacy", "078632145", "DOY Evosmou", "OK");
        Customer customer3 = new Customer("Georgiou Maria", "Retail", "112233445", "DOΥ Thessalonikis", "OK");
        
        customerCatalog.add(customer1);
        customerCatalog.add(customer2);
        customerCatalog.add(customer3);

        System.out.println();

        // 3. Κατασκευή και Αρχικοποίηση 4 Υπαλλήλων
        Employee employee1 = new Employee("Antoniou", "Warehouse", "warehouse_user");
        Employee employee2 = new Employee("Eleftheriou", "Customer Service", "service_user");
        Employee employee3 = new Employee("Sotiriou", "Cashier", "cashier_user");
        Employee employee4 = new Employee("Seller1", "Sales", "sales_user");
        
        employeeCatalog.add(employee1);
        employeeCatalog.add(employee2);
        employeeCatalog.add(employee3);
        employeeCatalog.add(employee4);

        System.out.println("\n=== ΚΑΤΑΧΩΡΙΣΗ ΠΑΡΑΓΓΕΛΙΩΝ ===");

        // 4. Κατασκευή και Συσχέτιση 4 Παραγγελιών
        // order1: customer1, περιλαμβάνει 10 product1 και 5 product3, εκτελείται από employee4 (Τιμολόγιο)
        Order order1 = new Order("order1", customer1, employee4);
        order1.addProduct(product1, 10);
        order1.addProduct(product3, 5);
        orderCatalog.add(order1);

        // order2: customer1, περιλαμβάνει 8 product2 και 12 product4, εκτελείται από employee4 (Τιμολόγιο)
        Order order2 = new Order("order2", customer1, employee4);
        order2.addProduct(product2, 8);
        order2.addProduct(product4, 12);
        orderCatalog.add(order2);

        // order3: customer2, περιλαμβάνει 20 product3, 10 product4, 6 product1, εκτελείται από employee4 (Τιμολόγιο)
        Order order3 = new Order("order3", customer2, employee4);
        order3.addProduct(product3, 20);
        order3.addProduct(product4, 10);
        order3.addProduct(product1, 6);
        orderCatalog.add(order3);

        // order4: customer3, περιλαμβάνει 1 product1, 2 product4, εκτελείται από employee3 στο ταμείο (Απόδειξη)
        Order order4 = new Order("order4", customer3, employee3);
        order4.addProduct(product1, 1);
        order4.addProduct(product4, 2);
        orderCatalog.add(order4);

        System.out.println("\n=== ΑΚΥΡΩΣΗ ΠΑΡΑΓΓΕΛΙΑΣ ===");
        
        // Διαγραφή του αντικειμένου order2 (Προσομοίωση ακύρωσης)
        // Σημείωση: Επειδή η ακύρωση γίνεται πριν προωθηθεί στην αποθήκη, επαναφέρουμε το απόθεμα
        for (OrderLine line : order2.getItems()) {
            // Αντιστροφή της μείωσης (επιστροφή στο απόθεμα)
            line.getProduct().reduceStock(-line.getQuantity());
        }
        orderCatalog.remove(order2);
        System.out.println("Object order2 has been deleted successfully (Order Canceled).");

        System.out.println("\n=== ΕΛΕΓΧΟΣ ΑΠΟΘΕΜΑΤΩΝ & ΑΝΑΠΛΗΡΩΣΗ ===");
        
        // Έλεγχος αποθεμάτων για όλα τα προϊόντα μετά την καταχώριση των παραγγελιών
        int supplierOrderCounter = 1;
        for (Product prod : productCatalog) {
            if (prod.getAvailableQuantity() < prod.getSafetyLimit()) {
                String soId = "supplierOrder" + supplierOrderCounter++;
                String reason = "Το απόθεμα του προϊόντος (" + prod.getAvailableQuantity() + ") έπεσε κάτω από το όριο ασφαλείας (" + prod.getSafetyLimit() + ").";
                
                // Δημιουργία αυτόματης παραγγελίας προμηθευτή (π.χ. 50 τεμάχια για το product3)
                int reorderQty = 50; 
                SupplierOrder sOrder = new SupplierOrder(soId, prod, reorderQty, reason);
                supplierOrderCatalog.add(sOrder);
            }
        }

        System.out.println("\n========================================");
        System.out.println("       ΤΕΛΙΚΗ ΕΚΤΥΠΩΣΗ ΚΑΤΑΛΟΓΩΝ        ");
        System.out.println("========================================");

        System.out.println("\n>>> ΚΑΤΑΛΟΓΟΣ ΠΡΟΪΟΝΤΩΝ <<<");
        for (Product p : productCatalog) {
            p.printData();
        }

        System.out.println("\n>>> ΚΑΤΑΛΟΓΟΣ ΠΕΛΑΤΩΝ <<<");
        for (Customer c : customerCatalog) {
            c.printData();
        }

        System.out.println("\n>>> ΚΑΤΑΛΟΓΟΣ ΥΠΑΛΛΗΛΩΝ <<<");
        for (Employee e : employeeCatalog) {
            e.printData();
        }

        System.out.println("\n>>> ΚΑΤΑΛΟΓΟΣ ΠΑΡΑΓΓΕΛΙΩΝ <<<");
        for (Order o : orderCatalog) {
            o.printData();
        }

        System.out.println("\n>>> ΚΑΤΑΛΟΓΟΣ ΠΑΡΑΓΓΕΛΙΩΝ ΠΡΟΜΗΘΕΥΤΗ <<<");
        for (SupplierOrder so : supplierOrderCatalog) {
            so.printData();
        }
    }
}
