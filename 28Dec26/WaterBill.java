
import java.util.Scanner;

public class WaterBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter water usage in kL:");
        double usage = sc.nextDouble();

        double charge = 0;
        double levy = 0;
        double rebate = 0;
        double total;

        // Calculate progressive slab charges
        if (usage <= 20) {
            charge = usage * 15;
        }
        else if (usage <= 50) {
            charge = (20 * 15) + (usage - 20) * 28;
        }
        else {
            charge = (20 * 15) + (30 * 28)
                    + (usage - 50) * 42;
        }

        // Check rebate
        if (usage < 15) {
            rebate = 100;
        }

        // Check levy
        if (usage > 60) {
            levy = charge * 12 / 100;
        }

        // Calculate final bill
        total = charge + levy - rebate;

        System.out.printf("Usage Charge: Rs %.2f%n", charge);
        System.out.printf("Levy (12%%): Rs %.2f%n", levy);
        System.out.printf("Total: Rs %.2f%n", total);

        sc.close();
    }
}
