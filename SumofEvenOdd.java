import java.util.*;
public class SumofEvenOdd{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        int Sum1=0;
        for(int i=0;i<=n;i++){
            if(i%2==0){
                sum+=i;
            }
            else{
                Sum1+=i;
            }
        }
        System.out.println("Sum of Even : "+sum);
        System.out.println("Sum of Odd : "+Sum1);
    }
}