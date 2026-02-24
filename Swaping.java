import java.util.*;

public class Swaping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        
        if(str.length() > 1) {
            char first = str.charAt(0);
            char last = str.charAt(str.length() - 1);
            String middle = str.substring(1, str.length() - 1);
            String swapped = last + middle + first;
            System.out.println(swapped);
        } else {
            System.out.println(str);
        }
    }
}
