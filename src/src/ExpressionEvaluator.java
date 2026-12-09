
public class ExpressionEvaluator {

    public static double evaluate(String input) {

        String[] parts = input.trim().split("\\s+");

        if (parts.length != 3) {
            throw new IllegalArgumentException(
                "Invalid expression!"
            );
        }

        double a = Double.parseDouble(parts[0]);
        String op = parts[1];
        double b = Double.parseDouble(parts[2]);

        switch (op) {

            case "+":
                return a + b;

            case "-":
                return a - b;

            case "*":
                return a * b;

            case "/":
                if (b == 0) {
                    throw new ArithmeticException(
                        "Division by zero is not allowed!"
                    );
                }
                return a / b;

            default:
                throw new IllegalArgumentException(
                    "Invalid operator!"
                );
        }
    }
}
