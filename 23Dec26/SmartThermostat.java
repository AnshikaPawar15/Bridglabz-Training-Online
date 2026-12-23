import java.util.Scanner;

public class SmartThermostat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Season (S/W): ");
        char season = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Room Temperature: ");
        int temp = sc.nextInt();

        String mode = "";

        if (season == 'S') {

            if (temp > 28) {
                mode = "High Cool";
            }
            else if (temp >= 23) {
                mode = "Eco Cool";
            }
            else {
                mode = "Fan Only";
            }

            System.out.println("Season: Summer");

        }
        else if (season == 'W') {

            if (temp < 16) {
                mode = "High Heat";
            }
            else if (temp <= 22) {
                mode = "Eco Heat";
            }
            else {
                mode = "Fan Only";
            }

            System.out.println("Season: Winter");

        }
        else {
            System.out.println("Invalid Season");
            return;
        }

        System.out.println("Temp: " + temp + " C -> Mode: " + mode);

        sc.close();
    }
}