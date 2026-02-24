import java.util.*;
public class TotalArray {
    public static int findTotal(int[] arr){
        int total = 0;
        for (int num:arr){
           total=total+num;
        }
        return total;
    }
        public static void main(String args[]){
            Scanner sc =new Scanner(System.in);
            String str=sc.nextLine();
            String[] words = str.split(" ");
            int [] arr=new int[words.length];
            for(int i=0;i<words.length;i++){
                arr[i]=Integer.parseInt(words[i]);
            }
            System.out.println("Total : "+findTotal(arr));
        }
    }