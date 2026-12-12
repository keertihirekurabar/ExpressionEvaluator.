import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("EXPRESSION EVALUATOR");

        while (true) {

            System.out.print("Enter expression (or exit): ");

            String input = sc.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Program terminated.");
                break;
            }

            try {
                double result = ExpressionEvaluator.evaluate(input);
                System.out.println("Result = " + result);

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("Expression attempt completed");
        }

        sc.close();
    }
}
