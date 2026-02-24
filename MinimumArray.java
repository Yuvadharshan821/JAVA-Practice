import java.util.*;
public class MinimumArray {
    public static int findmin(int[] arr){
        int min = arr[0];
        for (int num:arr){
            if(num<min)min=num;}
            return min;
        }
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            String str=sc.nextLine();
            String[] str1=str.split(" ");
            int[] arr=new int[str1.length];
            for(int i=0;i<str1.length;i++){
                arr[i]=Integer.parseInt(str1[i]);
            }
            System.out.println("MIN : "+findmin(arr));
        }
    }
