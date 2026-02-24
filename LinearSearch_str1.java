public class LinearSearch_str1 {
    public static int search(String[] arr, String key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equalsIgnoreCase(key)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String args[]) {
        String[] names = {"apple", "gua", "pineapple", "banana", "grapes"};
        System.out.println(search(names, "apple"));
        System.out.println(search(names, "BANANA"));
        System.out.println(search(names, "orange"));
    }
}
