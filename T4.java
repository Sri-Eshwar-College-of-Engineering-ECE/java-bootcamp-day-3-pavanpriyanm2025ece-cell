import java.util.Scanner;
public class BankAccount {
    int accountNumber;
    double balance;
    static String company = "State Bank";
    static {
       System.out.println("Welcome to "+company);
    }
    void Display() {
        System.out.println("Account Number: "+accountNumber);
        System.out.printf("Balance: %.0f\n",balance);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount bankaccount1 = new BankAccount();
        System.out.println("Enter the Account Number1: ");
        bankaccount1.accountNumber = scanner.nextInt();
        System.out.println("Enter the Balance: ");
        bankaccount1.balance = scanner.nextDouble();
        BankAccount bankaccount2 = new BankAccount();
        System.out.println("Enter the Account Number2: ");
        bankaccount2.accountNumber = scanner.nextInt();
        System.out.println("Enter the Balance: ");
        bankaccount2.balance = scanner.nextDouble();
        bankaccount1.Display();
        bankaccount2.Display();
    }
}