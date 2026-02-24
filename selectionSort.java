public class selectionSort {
    public static void selection(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
             int min = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
            }
    }
    public static void main(String[] args) {
        int[] arr = {6, 4, 3, 7, 3, 8, 6, 6, 5, 1};
        System.out.println("Before Sorting:");
        for (int x : arr) {
            System.out.print(x + " ");
        }
        selection(arr);
        System.out.println("\nAfter Sorting:");
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}
