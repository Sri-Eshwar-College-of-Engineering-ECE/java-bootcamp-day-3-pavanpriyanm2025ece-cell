import java.util.Scanner;
public class Employee {
    String employeeName;
    static int count = 0;
    void Display() {
        count++;
        System.out.println("Number of Employees: "+count);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Employee employee = new Employee();
        System.out.println("Enter the name of the Employee: ");
        employee.employeeName = scanner.next();
        System.out.println("Employee is added.");
        employee.Display();
    }
}