
public class Product {

	    private String name;
	    private String category;
	    private double price;
	    private int availableQuantity;
	    private int safetyLimit;

	    public Product(String name, String category, double price, int availableQuantity, int safetyLimit) {
	        this.name = name;
	        this.category = category;
	        this.price = price;
	        this.availableQuantity = availableQuantity;
	        this.safetyLimit = safetyLimit;
	        System.out.println("Object " + name + " has been created."); // Επιβεβαίωση δημιουργίας
	    }

	    public String getName() { return name; }
	    public int getAvailableQuantity() { return availableQuantity; }
	    public int getSafetyLimit() { return safetyLimit; }
	    
	    // Μείωση αποθέματος κατά την εκτέλεση παραγγελίας
	    public void reduceStock(int quantity) {
	        this.availableQuantity -= quantity;
	    }

	    // Μέθοδος εκτύπωσης δεδομένων προϊόντος
	    public void printData() {
	        System.out.println("----------------------------------------");
	        System.out.println("Όνομα Προϊόντος: " + name);
	        System.out.println("Κατηγορία: " + category);
	        System.out.println("Τιμή: " + price + " €");
	        System.out.println("Διαθέσιμη Ποσότητα: " + availableQuantity);
	        System.out.println("Όριο Ασφαλείας Αποθέματος: " + safetyLimit);
	    }
	}
	
