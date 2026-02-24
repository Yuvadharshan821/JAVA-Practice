import java.util.*;
public class LargestIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int a = -1;                    
        int b = Integer.MAX_VALUE;      
        int largestIndex = -1;
        int smallestIndex = -1;
        int index = 0;  
        while (num > 0){
            int digit = num % 10;
            if (digit > a) {
                a = digit;
                largestIndex = index;
            }
            if (digit < b) {
                b = digit;
                smallestIndex = index;
            }
            num = num / 10;
            index++;
        }
        System.out.println("Largest digit: " + a + " at index: " + largestIndex);
        System.out.println("Smallest digit: " + b + " at index: " + smallestIndex);
        }
        }