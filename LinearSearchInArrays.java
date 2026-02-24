import java.util.*;
public class LinearSearchInArrays{
    public static int search(int[] arr,int key){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key)return i;
        }
        return -1;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String[] words=str.split(" ");
        int[] arr=new int[words.length];
        for(int i=0;i<words.length;i++){
            arr[i]=Integer.parseInt(words[i]);
        }
        System.out.print("Enter key to search: ");
        int key=sc.nextInt();
        int result=search(arr,key);
        if(result==-1){
            System.out.println("Element not found");
        }else{
            System.out.println("Element found at index: "+result);
        }
    }
}