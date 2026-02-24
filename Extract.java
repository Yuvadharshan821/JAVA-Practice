import java.util.*;

class Extract {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String VOWELS = "";
        String CONSONANTS = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if ("aeiouAEIOU".indexOf(ch) != -1) {
                VOWELS = VOWELS + ch + ",";
            } 
            else if (Character.isLetter(ch)) {
                CONSONANTS = CONSONANTS + ch + ",";
            }
        }

        System.out.println("Vowels: " + VOWELS);
        System.out.println("Consonants: " + CONSONANTS);
    }
}
