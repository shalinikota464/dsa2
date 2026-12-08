
import java.util.Scanner;

class Sumbrute {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String n = sc.next();

        int sum = 0;

        for (int i = 0; i < n.length(); i++) {
            int digit = n.charAt(i) - '0';
            sum = sum + digit;
        }

        System.out.println("Sum of digits: " + sum);
    }
}
