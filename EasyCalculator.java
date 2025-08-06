import java.util.Scanner;

public class EasyCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask for first number
        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        // Ask for operator
        System.out.print("Enter operator (+, -, *, /): ");
        String op = input.next();

        // Ask for second number
        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        double result = 0;

        // Use simple if-else statements
        if (op.equals("+")) {
            result = num1 + num2;
        } else if (op.equals("-")) {
            result = num1 - num2;
        } else if (op.equals("*")) {
            result = num1 * num2;
        } else if (op.equals("/")) {
            if (num2 == 0) {
                System.out.println("Cannot divide by zero.");
                return;
            } else {
                result = num1 / num2;
            }
        } else {
            System.out.println("Invalid operator.");
            return;
        }

        // Show the result
        System.out.println("Result: " + result);
    }
}
