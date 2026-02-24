import java.util.*;
public class Arrays{
    public static int findMax(int[] arr){
        int max = arr[0];
        for (int num:arr){
            if(num>max)max=num;}
            return max;
        }
    public static int findmin(int[] arr){
        int min = arr[0];
        for (int num:arr){
            if(num<min)min=num;}
            return min;
        }
    public static int findTotal(int[] arr){
        int total=0;
        for(int num:arr){total=total+num;}
        return total;
    }
    public  static double findAverage(int[] arr){
        return(double) findTotal(arr)/arr.length;
    }
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str1=sc.nextLine();
        String[] words = str1.split(" ");
        int [] arr=new int[words.length];
        for(int i=0;i<words.length;i++){
            arr[i]=Integer.parseInt(words[i]);
        }
        System.out.println("MAX : "+findMax(arr));
        System.out.println("MIN : "+findmin(arr));
        System.out.println("TOTAL : "+findTotal(arr));
        System.out.println("Average : "+findAverage(arr));
        
    }
}

    