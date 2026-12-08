
import java.util.Scanner;
import java.util.HashMap;

class FirstRepeatingOptimized {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        boolean found = false;

        for (int i = 0; i < n; i++) {

            if (map.get(arr[i]) > 1) {
                System.out.println(
                    "First Repeating Element: " + arr[i]
                );

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No Repeating Element");
        }
    }
}

