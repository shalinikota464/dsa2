
import java.util.Scanner;
import java.util.HashMap;

class FrequencyOptimized {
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

            map.put(
                arr[i],
                map.getOrDefault(arr[i], 0) + 1
            );
        }

        System.out.print("Enter target: ");
        int target = sc.nextInt();

        int count = map.getOrDefault(target, 0);

        System.out.println("Frequency: " + count);
    }
}

