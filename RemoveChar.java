import java.util.Scanner;

class RemoveTwoChars {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();
        char ch1 = sc.nextLine().charAt(0);
        char ch2 = sc.nextLine().charAt(0);

        String result = str.replace(String.valueOf(ch1), "").replace(String.valueOf(ch2), "");

        System.out.println(result);

        sc.close();
    }
}
