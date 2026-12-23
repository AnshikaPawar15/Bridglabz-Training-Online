import java.util.Scanner;

public class Quadratic {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Not a quadratic equation");
        } 
        else {

            // Calculate discriminant
            double D = b * b - 4 * a * c;

            System.out.printf("Discriminant: %.2f%n", D);

            if (D > 0) {

                System.out.println("Nature: Two Real Roots");

                double root1 = (-b + Math.sqrt(D)) / (2 * a);
                double root2 = (-b - Math.sqrt(D)) / (2 * a);

                System.out.printf("Root 1: %.2f%n", root1);
                System.out.printf("Root 2: %.2f%n", root2);

            } 
            else if (D == 0) {

                System.out.println("Nature: Equal Real Roots");

                double root = -b / (2 * a);

                System.out.printf("Root: %.2f%n", root);

            } 
            else {

                System.out.println("Nature: Complex (No Real Roots)");
            }
        }

        sc.close();
    }
}