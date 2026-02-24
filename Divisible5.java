import java.util.*;
public class Divisible5{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the value of A : ");
        int A=sc.nextInt();
        if(A%5==0){
            System.out.println("DIVISIBLE BY 5");
        }
        else{
            System.out.println("NOT DIVISIBLE BY 5!");
        }
    }
    
}