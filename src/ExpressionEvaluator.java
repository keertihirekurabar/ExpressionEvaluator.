
public class ExpressionEvaluator {

    public static double evaluate(String input) {

        String[] parts = input.trim().split("\\s+");

        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid expression!");
        }

        double num1, num2;

        try {
            num1 = Double.parseDouble(parts[0]);
            num2 = Double.parseDouble(parts[2]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number!");
        }

        String operator = parts[1];

        switch (operator) {
            case "+":
                return num1 + num2;

            case "-":
                return num1 - num2;

            case "*":
                return num1 * num2;

            case "/":
                if (num2 == 0) {
                    throw new ArithmeticException(
                        "Division by zero is not allowed!"
                    );
                }
                return num1 / num2;

            default:
                throw new IllegalArgumentException("Invalid operator!");
        }
    }
}
