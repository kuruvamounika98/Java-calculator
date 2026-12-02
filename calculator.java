
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num1, num2;
        int result;
        char operator;

        System.out.println("===== JAVA CALCULATOR =====");

        System.out.print("Enter First Number: ");
        num1 = sc.nextInt();

        System.out.print("Enter Second Number: ");
        num2 = sc.nextInt();

        System.out.print("Enter Operator (+, -, *, /): ");
        operator = sc.next().charAt(0);

        switch (operator) {

            case '+':
                result = num1 + num2;
                System.out.println("Addition Result: " + result);
                break;

            case '-':
                result = num1 - num2;
                System.out.println("Subtraction Result: " + result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println("Multiplication Result: " + result);
                break;

            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Division Result: " + result);
                } else {
                    System.out.println("Error: Cannot divide by zero!");
                }
                break;

            default:
                System.out.println("Invalid Operator!");
        }

        System.out.println("==========================");

        sc.close();
    }
}
