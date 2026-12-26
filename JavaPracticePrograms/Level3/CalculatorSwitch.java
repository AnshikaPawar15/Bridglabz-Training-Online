import java.util.Scanner;
public class CalculatorSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("First: "); double a = sc.nextDouble();
        System.out.print("Second: "); double b = sc.nextDouble();
        System.out.print("Operator (+,-,*,/): "); String op = sc.next();
        switch (op) {
            case "+": System.out.println("Result: " + (a + b)); break;
            case "-": System.out.println("Result: " + (a - b)); break;
            case "*": System.out.println("Result: " + (a * b)); break;
            case "/": System.out.println(b != 0 ? "Result: " + (a / b) : "Cannot divide by zero"); break;
            default: System.out.println("Invalid Operator");
        }
        sc.close();
    }
}
