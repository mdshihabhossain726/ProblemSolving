import java.util.Scanner;

public class NestedTry {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the index to access: ");
        int index = scanner.nextInt();
        scanner.close();
        try {
            try {
                System.out.println("Accessing array at index " + index + ": " + array[index]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: Index " + index + " is out of bounds for array of size " + array.length);
            }
            int result = 10 / 0; // This will throw ArithmeticException
                System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }
        catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            System.out.println("Execution completed.");
        }
    }
}
