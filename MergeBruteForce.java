
import java.util.Scanner;
import java.util.Arrays;

class MergeBruteForce {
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

        for (int i = 0; i < n; i++) {
            result[i] = a[i];
        }

        for (int i = 0; i < m; i++) {
            result[n + i] = b[i];
        }

        Arrays.sort(result);

        System.out.println("Merged Array:");

        System.out.println(Arrays.toString(result));
    }
}
