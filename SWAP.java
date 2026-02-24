import java.util.*;
public class SWAP{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the value of A : ");
        int A=sc.nextInt();
        System.out.print("Enter the value of B : ");
        int B=sc.nextInt();
        int temp=A;
        A=B;
        B=temp;
    
        System.out.println("the VALUE of A : "+A);
        System.out.println("the value of B : "+B);

    }
}