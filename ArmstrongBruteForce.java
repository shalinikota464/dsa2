
import java.util.Scanner;

class ArmstrongBruteForce {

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

        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = n % 10;
            n = n / 10;
        }

        int sum = 0;

        for (int i = 0; i < count; i++) {

            int power = 1;

            for (int j = 1; j <= count; j++) {
                power = power * digits[i];
            }

            sum = sum + power;
        }

        if (sum == original) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }
    }
}
