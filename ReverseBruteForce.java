
import java.util.Scanner;
import java.util.Arrays;

class ReverseBruteForce {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] reverse = new int[n];

        int j = 0;

        for (int i = n - 1; i >= 0; i--) {

            reverse[j] = arr[i];
            j++;
        }

        System.out.println(Arrays.toString(reverse));
    }
}

