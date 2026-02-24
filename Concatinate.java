import java.util.Scanner;
class Concatinate {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first string:");
        String str1=sc.nextLine();
        System.out.println("Enter second string:");
        String str2=sc.nextLine();
        String result=str1.concat("").concat(str2);
        System.out.println("Concatenated String:");
        System.out.println(result);
    }
}