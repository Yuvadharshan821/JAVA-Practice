import java.util.*;
public class Extractnum{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("ENTER THE NUMBER : ");
        String n=sc.next();
        System.out.print("THE NUMBER TO BE EXTRACTED IS : ");
        int pos=sc.nextInt();
        if(pos>0 && pos<=n.length()){
            char ch=n.charAt(pos-1);
            System.out.println("EXTRACTED NUMBER IS : "+ch);
        }
        else{
            System.out.println("INVALID POSITION");
        }

    }
}