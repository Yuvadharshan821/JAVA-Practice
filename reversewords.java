import java.util.*;

class ReverseWordRuntime {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter comma-separated words:");
        String input = sc.nextLine();
        sc.close();

        String[] words = input.split(",");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String reversed = new StringBuilder(words[i].trim()).reverse().toString();
            result.append(reversed);

            if (i != words.length - 1) {
                result.append(",");
            }
        }

        System.out.println(result.toString());
    }
}
