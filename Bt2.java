public class Bt2 {

    public static void findSubStrings(String str, String subStr) {
        int strLength = str.length();
        int subStrLength = subStr.length();

        for (int i = 0; i <= strLength - subStrLength; i++) {
            String currentSubStr = str.substring(i, i + subStrLength);
            if (currentSubStr.equals(subStr)) {
                System.out.println("Found substring at index: " + i);
            }
        }
    }

    public static void main(String[] args) {
        String str = "ababcabc";
        String subStr = "abc";
        findSubStrings(str, subStr);
    }
}
