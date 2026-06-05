import java.util.Scanner;
public class Product {
    int productId;
    String productName;
    static int totalProducts=0;
    void Display() {
        totalProducts++;
        System.out.println("Product Id: "+productId);
        System.out.println("Product Name: "+productName);
        System.out.println("Total Number of Products: "+totalProducts);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Product product = new Product();
        System.out.println("Enter the Product Name: ");
        product.productName = scanner.next();
        System.out.println("Enter the ProductId: ");
        product.productId = scanner.nextInt();
        product.Display();
    }
}