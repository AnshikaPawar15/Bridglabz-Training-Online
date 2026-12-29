
public class TrainArrival {
    public static void main(String[] args) {

        int hour = 22;
        int minute = 45;
        int duration = 195;

        // Convert into total minutes and add duration
        int total = hour * 60 + minute + duration;

        // Calculate days ahead
        int days = total / 1440;

        // Calculate remaining minutes
        int remaining = total % 1440;

        // Convert remaining minutes into hours and minutes
        int hours = remaining / 60;
        int min = remaining % 60;

        // Display arrival time
        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",
                hours, min, days);
    }
}
