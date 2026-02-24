import java.util.*;
 class Replacing{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String replaced=str.replaceAll("[aeiouAEIOU]","#");
        System.out.println("After Replaced : "+replaced);
 }
 }