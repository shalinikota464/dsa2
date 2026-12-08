
import java.util.Scanner;
import java.util.HashSet;

class Abc{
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

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> result = new HashSet<>();

        for (int i = 0; i < n; i++) {
            set.add(a[i]);
        }

        for (int i = 0; i < m; i++) {

            if (set.contains(b[i])) {
                result.add(b[i]);
            }
        }

        System.out.println("Intersection: " + result);
    }
}
