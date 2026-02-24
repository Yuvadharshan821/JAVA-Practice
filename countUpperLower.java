import java.util.*;
class countUpperLower {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int upperCount = 0;
        int lowerCount = 0;

        for(char ch : str.toCharArray()){
            if(Character.isUpperCase(ch)) {
                upperCount++;
            } else if(Character.isLowerCase(ch)) {
                lowerCount++;
            }
        }
        System.out.println("Uppercase letters: " + upperCount);
        System.out.println("Lowercase letters: " + lowerCount);
    }
}