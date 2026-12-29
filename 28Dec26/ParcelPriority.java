
import java.util.Scanner;

public class ParcelPriority {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score = 0;

        System.out.println("Is parcel fragile? (true/false)");
        boolean fragile = sc.nextBoolean();

        System.out.println("Is parcel perishable? (true/false)");
        boolean perishable = sc.nextBoolean();

        System.out.println("Is delivery express? (true/false)");
        boolean express = sc.nextBoolean();

        System.out.println("Enter distance in km:");
        int distance = sc.nextInt();

        // Calculate priority score
        if (fragile) {
            score = score + 40;
        }

        if (perishable) {
            score = score + 50;
        }

        if (express) {
            score = score + 30;
        }

        if (distance > 200) {
            score = score + 20;
        }

        // Assign priority tier
        String tier;

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        }
        else if (score >= 40) {
            tier = "Tier-2 Fast";
        }
        else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score);
        System.out.println("Tier: " + tier);

        sc.close();
    }
}
