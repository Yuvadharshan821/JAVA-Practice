import java.util.*;
class Factorial2 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE NUMBER : ");
        int n = sc.nextInt();
        long fact = 1;
        int temp = n; // store original number for printing

        while (n >= 1) {
            fact = fact * n;
            n--;
        }

        System.out.println("FACTORIAL OF " + temp + " IS : " + fact);
    }
}
