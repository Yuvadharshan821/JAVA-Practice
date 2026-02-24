public class Backtracing1 {
    public static void singleSubset(int[] arr, int index, String current) {
        if (index == arr.length) {
            System.out.println(current);
            return;
        }
        singleSubset(arr, index + 1, current + arr[index] + " ");
        singleSubset(arr, index + 1, current);
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        singleSubset(arr, 0, "");
    }
}
