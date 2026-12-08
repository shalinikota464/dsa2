
import java.util.Scanner;

class Missing {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int[] arr = new int[n - 1];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 1; i <= n; i++) {

            boolean found = false;

            for (int j = 0; j < arr.length; j++) {

                if (i == arr[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Missing Number: " + i);
                break;
            }
        }
    }
}
