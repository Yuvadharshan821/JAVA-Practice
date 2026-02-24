public class insertionsortFor {
public static void insertion(int[] arr) {
int n = arr.length;
for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j;
            for (j = i - 1; j >= 0 && arr[j] > key; j--) {
                arr[j + 1] = arr[j];
            }
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {

        int[] arr = {9, 5, 1, 3, 7, 2};

        System.out.println("Before Sorting:");
        for (int x : arr) {
            System.out.print(x + " ");
        }

        insertion(arr);
        System.out.println("\nAfter Sorting:");
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}
