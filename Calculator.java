import java.util.*;
public class SimpleCalculator {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nCalculator Menu:");
            System.out.println("1. Add  2. Subtract  3. Multiply  4. Divide  0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if(choice == 0) break;

            System.out.print("Enter first number: ");
            int a = sc.nextInt();
            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            if(choice == 1) System.out.println("Sum = " + (a + b));
            else if(choice == 2) System.out.println("Difference = " + (a - b));
            else if(choice == 3) System.out.println("Product = " + (a * b));
            else if(choice == 4) {
                if(b != 0) System.out.println("Quotient = " + (a / b));
                else System.out.println("Cannot divide by zero!");
            }
            else System.out.println("Invalid choice!");
        } while(true);

        System.out.println("Calculator exited.");
    }
}
