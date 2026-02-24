public class MaximumArray {
    public static int findMax(int[] arr){
        int max = arr[0];
        for (int num:arr){
            if(num>max)max=num;}
            return max;
        }
        public static void main(String args[]){
            int [] arr={10,20,5,8};
            System.out.println("MAX : "+findMax(arr));
        }
    }