
import java.util.Scanner;

class ArmstrongOptimized {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Not an Armstrong Number");
            return;
        }

        int original = n;
        int temp = n;
        int count = 0;

        do {
            count++;
            temp = temp / 10;
        } while (temp > 0);

        int sum = 0;

        do {
            int digit = n % 10;
            int power = 1;

            for (int i = 1; i <= count; i++) {
                power = power * digit;
            }

            sum = sum + power;
            n = n / 10;

        } while (n > 0);

        if (sum == original) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }
    }
}
