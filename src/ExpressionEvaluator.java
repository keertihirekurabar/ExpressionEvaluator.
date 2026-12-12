// Jvdroid-main: 
public class ExpressionEvaluator {

    public static double evaluate(String input) {
        String[] parts = input.trim().split("\\s+");

        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid expression!");
        }

        double a, b;

        try {
            a = Double.parseDouble(parts[0]);
            b = Double.parseDouble(parts[2]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number!");
        }

        switch (parts[1]) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) {
                    throw new ArithmeticException("Division by zero is not allowed!");
                }
                return a / b;
            default:
                throw new IllegalArgumentException("Invalid operator!");
        }
    }
}
