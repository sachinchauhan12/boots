import java.util.Scanner;

class HomeWork {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First number");
        double num1 = sc.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        System.out.println("operator" + operator);
        double num2 = sc.nextDouble();
        double result;
        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println("Result: " + result);
                break;
            case '-':
                result = num1 - num2;
                System.out.println("Result: " + result);
                break;
            case '*':
                result = num1 - num2;
                System.out.println("Result: " + result);
                break;
            default:
                break;
        }

    }
}