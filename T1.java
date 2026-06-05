import java.util.Scanner;
public class Student {
    String name;
    int rollNo;
    void Display() {
        System.out.println("Name: "+name);
        System.out.println("Rollno: "+rollNo);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student s1 = new Student();
        Student s2 = new Student();
        System.out.println("Enter the name of Student1: ");
        s1.name = scanner.next();
        System.out.println("Enter the Rollno of Student1: ");
        s1.rollNo = scanner.nextInt();
        System.out.println("Enter the name of Student2: ");
        s2.name = scanner.next();
        System.out.println("Enter the Rollno of Student1: ");
        s2.rollNo =scanner.nextInt();
        s1.Display();
        s2.Display();
    }
}