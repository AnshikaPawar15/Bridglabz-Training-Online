import java.util.*;

public class BankDeposit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] deposits = new int[5];

        System.out.println("Enter 5 deposit amounts:");

        for (int i = 0; i < 5; i++) {
            deposits[i] = sc.nextInt();
        }

        int total = 0;

        for (int i = 0; i < deposits.length; i++) {

            if (deposits[i] == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }

            if (deposits[i] == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }

            System.out.println("Counted slip: Rs " + deposits[i]);

            total = total + deposits[i];
        }

        System.out.println("Audited Valid Total: Rs " + total);

        sc.close();
    }
}