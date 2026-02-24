import java.util.*;
class items{
    int w,p;
    double ratio;

    items(int w,int p){
        this.w=w;
        this.p=p;
        ratio=(double)p/w;
    }
}
public class Greedy4{
    public static void main(String[] args) {
        items[] item={
            new items(10, 60),
            new items(20, 100),
            new items(30,120)
        };
        int capacity=50;

        double profit=0.0;
        Arrays.sort(item,(a,b)->Double.compare(a.ratio, b.ratio));
        
        for(items it:item){
            if(capacity>=it.w){
                profit+=it.p;
                capacity-=it.w;
            }else{
                profit+=(capacity*it.ratio);
            }
        }System.out.println(profit);

    }
}