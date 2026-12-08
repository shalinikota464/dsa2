
import java.util.Scanner;
import java.util.Arrays;

class RemoveDuplicatesBruteForce {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter sorted elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] result = new int[n];
        int count = 0;

        for (int i = 0; i < n; i++) {

            boolean found = false;

            for (int j = 0; j < count; j++) {

                if (arr[i] == result[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                result[count] = arr[i];
                count++;
            }
        }

        System.out.println("Unique elements:");

        for (int i = 0; i < count; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
