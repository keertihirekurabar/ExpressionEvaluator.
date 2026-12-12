import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("EXPRESSION EVALUATOR");
        System.out.println("Student: Keerti M Hirekurabar");

        while (true) {
            System.out.print("Enter expression (or exit): ");

            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Calculator closed.");
                break;
            }

            try {
                double result = ExpressionEvaluator.evaluate(input);
                System.out.println("Result = " + result);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}
