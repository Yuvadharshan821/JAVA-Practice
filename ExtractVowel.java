import java.util.*;
public class ExtractVowel{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String st=sc.nextLine();
        String vowels="";
        String consonants="";
        for(int i=0;i<st.length();i++){
            char ch=st.charAt(i);
            if(ch=='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u'|| ch=='A'|| ch=='E'|| ch=='I'|| ch=='O'|| ch=='U'){
                vowels=vowels+ch+",";
            }
            else{
                consonants=consonants+ch+",";
            }
        }
        System.out.println("the vowels inthe Strings are:"+vowels);
        System.out.println("the consonants in the Strings are:"+consonants);
    }
}