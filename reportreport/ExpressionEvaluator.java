
import java.util.Scanner;

public class ExpressionEvaluator {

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

                String[] parts = input.split("\\s+");

                if (parts.length != 3) {
                    throw new IllegalArgumentException(
                        "Invalid expression!"
                    );
                }

                double a = Double.parseDouble(parts[0]);
                String op = parts[1];
                double b = Double.parseDouble(parts[2]);

                double result = 0;

                switch (op) {

                    case "+":
                        result = a + b;
                        break;

                    case "-":
                        result = a - b;
                        break;

                    case "*":
                        result = a * b;
                        break;

                    case "/":
                        if (b == 0) {
                            throw new ArithmeticException(
                                "Division by zero is not allowed!"
                            );
                        }
                        result = a / b;
                        break;

                    default:
                        throw new IllegalArgumentException(
                            "Invalid operator!"
                        );
                }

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

