import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Comma separated values:");
        String input = sc.nextLine();
        String[] parts = input.split(",");
        int num1 = Integer.parseInt(parts[0].trim());
        int num2 = Integer.parseInt(parts[1].trim());
        int sum = num1 + num2;
        System.out.println(num1 + "+" + num2 + "=" + sum);
        sc.close();
    }
}
