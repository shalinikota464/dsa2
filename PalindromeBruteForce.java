import java.util.Scanner;
public class PalindromeBruteForce {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int n=sc.nextInt();
        int original=n;
        int reverse=0;
        while (n>0) {
            int digit=n%10;
            reverse=reverse*10+digit;
            n=n/10;
        }
        if(original>=0 && original==reverse){
            System.out.println("palindrome");
         }
         else{
            System.out.println(" Not palindrome");
         }
    }
    
}
