import java.util.*;
public class Method1{
    public static int square(int n)
    {
        return n*n;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("THE SQUARE OF THE NUMBER N IS : "+(square(n)));
    }
}