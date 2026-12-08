
import java.util.Scanner;
import java.util.Arrays;

class MergeOptimized {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first array size: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter first sorted array:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter second array size: ");
        int m = sc.nextInt();

        int[] b = new int[m];

        System.out.println("Enter second sorted array:");

        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }

        int[] result = new int[n + m];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < n && j < m) {

            if (a[i] < b[j]) {
                result[k] = a[i];
                i++;
            } else {
                result[k] = b[j];
                j++;
            }

            k++;
        }

        while (i < n) {
            result[k] = a[i];
            i++;
            k++;
        }

        while (j < m) {
            result[k] = b[j];
            j++;
            k++;
        }

        System.out.println("Merged Array:");

        System.out.println(Arrays.toString(result));
    }
}
