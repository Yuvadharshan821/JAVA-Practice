import java.util.*;
public class CountDigits {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int even = 0, odd = 0;
        int temp = n;

        while(temp > 0) {
            int digit = temp % 10;
            if(digit % 2 == 0) even++;
            else odd++;
            temp = temp / 10;
        }

        System.out.println("Even digits: " + even);
        System.out.println("Odd digits: " + odd);
    }
}
