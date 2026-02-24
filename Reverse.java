import java.util.Scanner;
public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String yuva = new StringBuilder(str).reverse().toString();
        System.out.println("Reversed string: " + yuva);
    }
}
