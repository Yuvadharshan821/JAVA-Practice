import java.util.*;
class LargestWord{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str1=sc.nextLine();
        String[] words = str.split(" ");
        String largest="";
        for(String word :words){
            if(word.length()>largest.length()){
                largest=word;

            }
        }
        System.out.println("Largest Word : "+largest);
    }
}