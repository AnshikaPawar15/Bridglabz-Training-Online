
public class PrimeNumberRange {

    public static void main(String[] args) {

        int count = 0;

        System.out.print("Prime Numbers: ");

        for (int num = 10; num <= 30; num++) {

            int flag = 0;

            for (int i = 2; i < num; i++) {

                if (num % i == 0) {
                    flag = 1;
                    break;
                }
            }

            if (flag == 0) {
                System.out.print(num + " ");
                count++;
            }
        }

        System.out.println("\nTotal Prime Numbers: " + count);
    }
}
