import java.util.*;
public class SumofDigitsRecurssion{
    public static int sumOfDigits(int n){
        if(n==0){
            return 0;
        }
        else{
            return n % 10 + sumOfDigits(n / 10);
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("Sum of Digits : "+sumOfDigits(n));
    }
}