
import java.util.Scanner;

class RemoveDuplicatesOptimized {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter sorted elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (n == 0) {
            System.out.println("Empty Array");
            return;
        }

        int i = 0;

        for (int j = 1; j < n; j++) {

            if (arr[i] != arr[j]) {

                i++;

                arr[i] = arr[j];
            }
        }

        System.out.println("Unique elements:");

        for (int k = 0; k <= i; k++) {
            System.out.print(arr[k] + " ");
        }
    }
}
