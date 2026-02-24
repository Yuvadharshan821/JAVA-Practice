import java.util.*;

public class SecondLargest {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER THE SIZE OF ARRAY : ");

        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("ENTER THE ARRAY : ");
            arr[i] = sc.nextInt();
        }

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && first != num) {
                second = num;
            }
        }

        System.out.println("Second Largest Element is : " + second);
        System.out.println("First Largest Element is : "+first);
    }
}