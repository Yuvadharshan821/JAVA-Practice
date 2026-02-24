public class LinearSearch_int{
    public static int search(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key)
                return i;
        }
        return -1;
    }

    public static void main(String args[]) {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println(search(arr, 30));
        System.out.println(search(arr, 60));
    }
}
