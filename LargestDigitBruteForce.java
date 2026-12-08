
import java.util.Scanner;

class LargestDigitBruteForce {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        n = Math.abs(n);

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

        int max = digits[0];

        for (int i = 1; i < count; i++) {
            if (digits[i] > max) {
                max = digits[i];
            }
        }

        System.out.println("Largest digit: " + max);
    }
}
