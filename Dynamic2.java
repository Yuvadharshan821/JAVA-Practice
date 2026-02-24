import java.util.*;

class Dynamic2 {

    static int[] dp = new int[100];

    static int fib(int n) {
        if (n <= 1) return n;
        if (dp[n] != -1) return dp[n];
        dp[n] = fib(n - 1) + fib(n - 2);
        return dp[n];
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Arrays.fill(dp, -1);
        for (int i = 0; i < n; i++) {
            System.out.print(fib(i) + ",");
        }
    }
}
