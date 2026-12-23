
public class Problem1 {
    public static void main(String[] args) {

        int[] units = {180, 220, 195, 310, 275, 200};

        int sum = 0;
        int highest = units[0];
        int highestMonth = 1;

        // Calculate total and find highest usage
        for (int i = 0; i < units.length; i++) {

            sum += units[i];

            if (units[i] > highest) {
                highest = units[i];
                highestMonth = i + 1;
            }
        }

        double average = sum / 6.0;

        int count = 0;

        // Count months having usage above average
        for (int i = 0; i < units.length; i++) {

            if (units[i] > average) {
                count++;
            }
        }

        System.out.println("Average Usage: " + average);
        System.out.println("Highest Usage Month: " + highestMonth);
        System.out.println("Highest Units: " + highest);
        System.out.println("Above Average Months: " + count);
    }
}
