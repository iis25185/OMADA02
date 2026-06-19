
public class Employee {

	private String fullName;
    private String role;
    private String userAccountType;

    public Employee(String fullName, String role, String userAccountType) {
        this.fullName = fullName;
        this.role = role;
        this.userAccountType = userAccountType;
        System.out.println("Object " + fullName + " has been created.");
    }

    public String getFullName() { return fullName; }

    public void printData() {
        System.out.println("----------------------------------------");
        System.out.println("Όνομα Υπαλλήλου: " + fullName);
        System.out.println("Ρόλος: " + role);
        System.out.println("Τύπος Λογαριασμού: " + userAccountType);
    }
}
