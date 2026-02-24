import java.util.*;
public class Method2{
    public static int max(int a,int b){
        if(a>b){ return a;}
        else{return b;}
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a =sc.nextInt();
        int b=sc.nextInt();
        System.out.println("THE BIGGER NUMBER IS : "+(max(a,b)));
    }
}