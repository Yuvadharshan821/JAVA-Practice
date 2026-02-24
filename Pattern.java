import java.util.*;
public class Pattern {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++) {           // Outer loop → rows
            for(int j = i; j <= n - 1; j++) {   // Inner loop → spaces
                System.out.print(" ");
            }
            for(int k = 1; k <= i; k++) {       // Inner loop → stars
                System.out.print("*");
            }
            System.out.println();                // Move to next row
        }
    }
}
