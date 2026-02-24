import java.util.*;
 class Stringdigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        boolean isDigitOnly=str.matches("[0-9]+");
        System.out.println(isDigitOnly);
        sc.close();
    }   
}