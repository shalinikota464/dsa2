
import java.util.Scanner;
import java.util.Arrays;

class MoveZerosBruteForce {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] result = new int[n];
        int index = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] != 0) {
                result[index] = arr[i];
                index++;
            }
        }

        System.out.println(Arrays.toString(result));
    }
}
