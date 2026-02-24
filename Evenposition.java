import java.util.*;
 class Evenposition {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.println("EVEN POSITION CHARACTERS ARE:");
        for(int i=1;i<str.length();i=i+2){
            System.out.print(str.charAt(i)+" ");
        }
    }
 }