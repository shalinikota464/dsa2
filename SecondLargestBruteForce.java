
import java.util.Scanner;
import java.util.Arrays;

class SecondLargestBruteForce {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        int largest = arr[n - 1];
        boolean found = false;

        for (int i = n - 2; i >= 0; i--) {

            if (arr[i] != largest) {
                System.out.println(
                    "Second Largest: " + arr[i]
                );
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Second largest does not exist");
        }
    }
}
