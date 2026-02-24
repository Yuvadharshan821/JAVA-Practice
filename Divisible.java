import java.util.*;
public class Divisible {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean found = false;  // declare and initialize

        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.print(i + ",");
                found = true;  // set true when found
            }
        }

        if (!found) {
            System.out.print("No such number");
        }
    }
}
