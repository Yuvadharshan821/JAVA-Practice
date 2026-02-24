import java.util.*;
public class Palindrome {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE NUMBER : ");
        int n = sc.nextInt();
        int original = n;
        int reverse = 0;

        while (n > 0) {
            int r = n % 10;
            reverse = reverse * 10 + r;
            n = n / 10;
        }

        if (original == reverse) {
            System.out.println("PALINDROME NUMBER");
        } else {
            System.out.println("NOT A PALINDROME NUMBER");
        }
    }
}
