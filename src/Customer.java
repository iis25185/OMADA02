
public class Customer {

	private String name;
    private String customerType; // "Pharmacy" (Χονδρική) ή "Retail" (Λιανική)
    private String afm;
    private String doy;
    private String status;

    public Customer(String name, String customerType, String afm, String doy, String status) {
        this.name = name;
        this.customerType = customerType;
        this.afm = afm;
        this.doy = doy;
        this.status = status;
        System.out.println("Object " + name + " has been created.");
    }

    public String getName() { return name; }
    public String getAfm() { return afm; }
    public String getCustomerType() { return customerType; }

    public void printData() {
        System.out.println("----------------------------------------");
        System.out.println("Επωνυμία/Ονοματεπώνυμο: " + name);
        System.out.println("Τύπος Πελάτη: " + customerType);
        System.out.println("ΑΦΜ: " + afm);
        System.out.println("ΔΟΥ: " + doy);
        System.out.println("Κατάσταση Πελάτη: " + status);
    }	
}
