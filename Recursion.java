public class Recursion {
    public static int fibi(int n){
        if(n<=1){
            return n;
        }//System.out.println(fibi(n)+fibi(n-1));
        return fibi(n-1)+fibi(n-2);
    }public static void main(String[] args) {
        int n=5;
        System.out.println(fibi(n));
    }
}