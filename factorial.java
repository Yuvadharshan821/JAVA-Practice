import java.util.Scanner;

class factorial {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER A NUMBER : ");
        int n = sc.nextInt();
        long F = 1;

        for(int i = 1; i <= n; i++) {
            F *= i;
        }

        System.out.println(F);
    }
}
