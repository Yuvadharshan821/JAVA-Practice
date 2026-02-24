import java.util.Scanner;
import java.util.Arrays;

public class Add {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String[] parts = line.split(",");
        int n = parts.length;
        int[] arr = new int[n];
        int sum = 0;
        for (int index = 0; index < n; index++) {
            arr[index] = Integer.parseInt(parts[index].trim());
            sum += arr[index];
        }
        double average = (double) sum / n;
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        sc.close();
    }
}
