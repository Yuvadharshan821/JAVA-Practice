import java.util.*;
public class IncrementBy1{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int num=sc.nextInt();
        int result=0;
        int place=1;
        while(num>0){
            int digit=num%10;
            digit=(digit+1)%10;
            result+=digit*place;
            place*=10;
            num/=10;
        }
        System.out.println("AFTER THE INCREMENT THE VALUE IS : "+result);
    }
}