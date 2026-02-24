import java.util.Scanner;
class multiplication{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("ENTER A NUMBER : ");
        int n=sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(n+" * "+i+" = "+(n*i));
        }
    }
}