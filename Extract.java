import java.util.Scanner;
public class Extract {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String yuva = sc.nextLine().toLowerCase();
        String vowels = "";
        String consonants = "";
        String numbers = "";
        String special = "";

        for(int i = 0; i < yuva.length(); i++){
            char ch = yuva.charAt(i);
            if(ch >= 'a' && ch <= 'z'){
                if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                vowels+= ch;
            } else {
                consonants += ch;
            }
        }
        else if(ch>='0' && ch<='9'){
            numbers += ch;

        }
        else{
            special += ch;
        }
        }
        System.out.println("Vowels in the string: " + vowels);
        System.out.println("Consonants in the string: " + consonants);
        System.out.println("Numbers in the string: " + numbers);
        System.out.println("Special characters in the string: " + special);
    }
}
