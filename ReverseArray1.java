import java.util.Arrays;

/*public class ReverseArray1{
    public static void reverse(int[] arr){
        int i=0,j=arr.length-1;
        while(i<j){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }

    public static void main(String args[]){
        int[] arr={1,2,3,4,5};
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }
}
*/import java.util.*;

public class ReverseArray1{
    public static void reverse(int[] arr){
        int i=0, j=arr.length-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        reverse(arr);

        System.out.println("Reversed Array: " + Arrays.toString(arr));
    }
}

