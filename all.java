import java.util.InputMismatchException;
import java.util.Scanner;

public class E2 {
    public static void main(String[] args) {
        // Use try-with-resources to ensure Scanner is closed
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter two integers (a b): ");
            int a = sc.nextInt();
            int b = sc.nextInt();

            try {
                int result = a / b;
                System.out.println("Result: " + result);
            } catch (ArithmeticException e) {
                System.out.println("Cannot divide by zero");
            }

        } catch (InputMismatchException ime) {
            System.out.println("Invalid input. Please enter integers.");
        }
    }
}
