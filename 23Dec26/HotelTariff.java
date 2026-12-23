import java.util.Scanner;

public class HotelTariff {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter room type (S/D/U): ");
        char room = sc.next().charAt(0);

        System.out.print("Enter nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak season? (true/false): ");
        boolean peak = sc.nextBoolean();

        System.out.print("Weekend? (true/false): ");
        boolean weekend = sc.nextBoolean();

        System.out.print("Breakfast? (true/false): ");
        boolean breakfast = sc.nextBoolean();

        double base = 0;

        // Select room price
        if (room == 'S') {
            base = 2500;
        }
        else if (room == 'D') {
            base = 4000;
        }
        else if (room == 'U') {
            base = 7000;
        }
        else {
            System.out.println("Invalid room type");
            return;
        }

        // Peak season charge
        if (peak) {
            base = base + (base * 25 / 100);
        }

        // Weekend charge
        if (weekend) {
            base = base + 500;
        }

        // Breakfast charge
        if (breakfast) {
            base = base + 350;
        }

        double total = base * nights;

        System.out.printf("Nightly Rate: Rs %.2f%n", base);
        System.out.printf("3-Night Total: Rs %.2f%n", total);

        sc.close();
    }
}