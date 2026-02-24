import java.util.Scanner;
public class Counting {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String yuva=sc.nextLine().toLowerCase();
        int vowels=0;
        int consonants=0;
        int special=0;
        int number=0;
        for(int i=0;i<yuva.length();i++){
            char ch=yuva.charAt(i);
            if(ch>='a' && ch<='z'){
                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){~
                    vowels++;
                }else{
                    consonants++;
                }
            } else if(ch>='0' && ch<='9'){
                number++;
            } else if(ch!=' '){
                special++;
            }
        }
        System.out.println("Number of vowels: "+vowels);
        System.out.println("Number of consonants: "+consonants);
        System.out.println("Number of special characters: "+special);
        System.out.println("number of numbers:"+number);
    }
}
