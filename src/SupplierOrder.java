
public class SupplierOrder {
	private String supplierOrderId;
    private Product product;
    private int orderQuantity;
    private String reason;

    public SupplierOrder(String supplierOrderId, Product product, int orderQuantity, String reason) {
        this.supplierOrderId = supplierOrderId;
        this.product = product;
        this.orderQuantity = orderQuantity;
        this.reason = reason;
        System.out.println("Object " + supplierOrderId + " has been created automatically.");
    }

    public void printData() {
        System.out.println("----------------------------------------");
        System.out.println("Κωδικός Παραγγελίας Προμηθευτή: " + supplierOrderId);
        System.out.println("Προϊόν που Παραγγέλθηκε: " + product.getName());
        System.out.println("Ποσότητα Παραγγελίας: " + orderQuantity);
        System.out.println("Λόγος Δημιουργίας: " + reason);
    }
}
