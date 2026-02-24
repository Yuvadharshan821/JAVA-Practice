import java.util.*;
public class Method4{
    public static int countVowels(String s){
        int vowelCount=0;
        String str=s.toLowerCase();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                vowelCount++;
            }
        }
        return vowelCount;

            }
            public static void main(String args[]){
                Scanner sc=new Scanner(System.in);
                String s=sc.nextLine();
                System.out.println(countVowels(s));
            }
        }
