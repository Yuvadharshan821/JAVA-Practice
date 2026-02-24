import java.util.*;
public class Dynamic4{
    public static int sum(int[] arr,int target){
        int [][] dp=new int[arr.length+1][target+1];
        dp[0][0]=1;
        for(int i=1;i<=arr.length;i++){
            for(int s=0;s<=target;s++){
                dp[i][s]=dp[i-1][s];
                if(s>=arr[i-1]){
                    dp[i][s]+=dp[i-1][s-arr[i-1]];
                }
            }
        }return dp[arr.length][target];
    }
    public static void main(String[] args) {
        int[] arr={3,2,5};
        int target=5;
        System.out.println(sum(arr,target));
    }
}