import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String studentId = "27710";

        // Product input
        System.out.print("Enter product name: ");
        String productName = sc.nextLine();
        System.out.print("Enter product code: ");
        String productCode = sc.nextLine();
        System.out.print("Enter product price: ");
        double price = sc.nextDouble();
        sc.nextLine();
        Product product = new Product(productName, productCode, price);

        // Shipping input
        System.out.print("Enter shipping address: ");
        String shippingAddress = sc.nextLine();
        System.out.print("Enter shipping cost: ");
        double shippingCost = sc.nextDouble();
        sc.nextLine();
        Shipping shipping = new Shipping(shippingAddress, shippingCost);

        // OrderRecord
        OrderRecord orderRecord = new OrderRecord(product.getPrice(), shipping.getShippingCost());
        double totalAmount = orderRecord.calculateTotalAmount();
        System.out.println("Total Amount: " + totalAmount + studentId);
    }
}
