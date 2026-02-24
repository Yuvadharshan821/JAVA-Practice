import java.util.*;
public class RangeSum{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n=sc.nextInt();
        int Sum=0;
        for(int i=0;i<=n;i++){
            Sum+=i;
        }
        System.out.println(Sum);
    }
}