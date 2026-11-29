import java.util.Scanner;

public class ArithmeticExc {
    public static void main(String[] args) {
        int a;
        int b;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number (a): ");
        a = scanner.nextInt();
        System.out.print("Enter the second number (b): ");
        b = scanner.nextInt();
        scanner.close();
        try {
            int result = a / b; // This will throw ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }
        finally {
            System.out.println("Execution completed.");
        }
    }
}