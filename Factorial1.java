import java.util.*;
public class Factorial1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER THE NUMBER :");
        int n = sc.nextInt();
        long fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        System.out.println("FACTORIAL OF " + n + " IS : " + fact);
    }
}
