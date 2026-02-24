import java.util.*;
class task1{
    public static void main(String args[]){
        int start []={1,3,6,5,2};
        int end []={3,6,8,7,5};
        int n=start.length;
        int lastend=end[0];
        System.out.println("Activity 0:"+start[0]+"-"+end[0]+" ");
        for(int i=1;i<n;i++){
            if(start[i]>=lastend){
                System.out.println("Activity "+i+":"+start[i]+"-"+end[i]+" ");
                lastend=end[i];
            }
        }
    }
}