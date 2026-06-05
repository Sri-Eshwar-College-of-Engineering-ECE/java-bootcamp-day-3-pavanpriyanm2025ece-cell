import java.util.Scanner;
public class Car {
    String brand;
    double price;
    static String company = "ABC Motors";
    static {
       System.out.println("Welcome to "+company);
    }
    void Display() {
        System.out.println("Brand: "+brand);
        System.out.printf("Price: %.0f\n",price);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Car car1 = new Car();
        System.out.println("Enter the Brand of Car1: ");
        car1.brand = scanner.next();
        System.out.println("Enter the price of Car1: ");
        car1.price = scanner.nextDouble();
        Car car2 = new Car();
        System.out.println("Enter the Brand of Car2: ");
        car2.brand = scanner.next();
        System.out.println("Enter the price of Car2: ");
        car2.price = scanner.nextDouble();
        Car car3 = new Car();
        System.out.println("Enter the Brand of Car3: ");
        car3.brand = scanner.next();
        System.out.println("Enter the price of Car3: ");
        car3.price = scanner.nextDouble();
        car1.Display();
        car2.Display();
        car3.Display();
    }
}