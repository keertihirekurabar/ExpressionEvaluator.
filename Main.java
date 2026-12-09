
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== EXPRESSION EVALUATOR ===");

        while (true) {

            System.out.print("Enter expression (or exit): ");

            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Calculator closed.");
                break;
            }

            try {
                double result =
                    ExpressionEvaluator.evaluate(input);

                System.out.println("Result = " + result);

            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number!");

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());

            } finally {
                System.out.println("Expression attempt completed.");
            }
        }

        sc.close();
    }
}
