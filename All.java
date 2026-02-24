import java.util.*;
class All{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int A=sc.nextInt();
        int B=sc.nextInt();
        if(A>0){System.out.println("A  IS POSITIVE");}
        else{System.out.println("A IS NEAGTIVE!");}
        if(B>0){System.out.println("B IS POSITIVE");}
        else{System.out.println("B IS NEGATIVE");}
        if(A==B){System.out.println("THE NUMBERS ARE EQUAL");}
        else{System.out.println(" A AND B ARE NOT EQUAL!");}
        if(A%5==0){System.out.println("A IS DIVISIBLE BY 5");}
        else{System.out.println("A  IS NOT DIVISIBLE BY 5");}
        if(B%5==0){System.out.println("B IS DIVISIBLE BY 5");}
        else{System.out.println("B IS NOT DIVISIBLE 5");}
    }
}