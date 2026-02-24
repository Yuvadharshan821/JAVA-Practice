public class LinearSearch_str {
    public static int search(String[] arr, String key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(key)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String args[]) {
        String[] names = {"apple", "gua", "pineapple", "banana", "grapes"};
        System.out.println(search(names, "apple"));  
        System.out.println(search(names, "banana")); 
        System.out.println(search(names, "BANANA")); 
    }
}
