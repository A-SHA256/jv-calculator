import java.util.Scanner;

public class Main {
    static double calculator(double x, double y, char operator) throws Exception {
        if (!(operator == '+' || operator == '-' || operator == '/' || operator == '*')) {
            throw new Exception("Invalid operator");
        }
        if (operator == '/' && y == 0) {
            throw new ArithmeticException("Can't divide by zero");
        }

        double result;
        switch(operator) {
            case '+':
                result = x + y;
                break;
            case '-':
                result = x - y;
                break;
            case '/':
                result =  x / y;
                break;
            case '*':
                result =  x * y;
                break;
            default:
                result = 0;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double a;
        double b;
        double result;
        char op;

        String[] values;

        while(true) {
            System.out.println("Please type in an arithmetic expression with each value separated with spaces: ");
            if (scanner.hasNextLine()) {
                try {
                    values = scanner.nextLine().split(" ");
                    a = Double.parseDouble(values [0]);
                    b = Double.parseDouble(values [2]);
                    op = values [1].charAt(0);
                    result = calculator(a, b, op);
                    System.out.println("The result is " + result);
                    break;
                }
                catch (Exception e)
                {
                    System.out.println("Couldn't parse input, please try again");
                    scanner.nextLine();
                }

            }
        }
    }
}