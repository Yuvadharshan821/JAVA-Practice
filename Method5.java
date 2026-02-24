import java.util.*;

public class Method5 {
    public static int sumDigits(int n) {
        int sum = 0;
        while(n > 0) {
            sum += n % 10;   // add last digit
            n /= 10;         // remove last digit
        }
        return sum;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Sum of digits = " + sumDigits(n));
    }
}
