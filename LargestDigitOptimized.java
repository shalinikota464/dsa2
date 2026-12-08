
import java.util.Scanner;

class LargestDigitOptimized {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        n = Math.abs(n);

        int max = 0;

        do {
            int digit = n % 10;

            if (digit > max) {
                max = digit;
            }

            n = n / 10;

        } while (n > 0);

        System.out.println("Largest digit: " + max);
    }
}
