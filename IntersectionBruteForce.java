
import java.util.Scanner;
import java.util.Arrays;

class IntersectionBruteForce {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter first array:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter second array size: ");
        int m = sc.nextInt();

        int[] b = new int[m];

        System.out.println("Enter second array:");

        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        int[] result = new int[Math.min(n, m)];
        int count = 0;

        for (int i = 0; i < n; i++) {

            boolean found = false;

            for (int j = 0; j < m; j++) {

                if (a[i] == b[j]) {
                    found = true;
                    break;
                }
            }

            if (found) {

                boolean duplicate = false;

                for (int k = 0; k < count; k++) {

                    if (result[k] == a[i]) {
                        duplicate = true;
                        break;
                    }
                }

                if (!duplicate) {
                    result[count] = a[i];
                    count++;
                }
            }
        }

        System.out.println("Intersection:");

        for (int i = 0; i < count; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
