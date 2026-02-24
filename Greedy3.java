import java.util.*;
public class Greedy3{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int[] notes={500,200,100,50,10,5,2,1};
        System.out.print("Enter the amount:");
        int amount=sc.nextInt();
        int total=0;
        System.out.print("notes used:\n");
        for(int i=0;i<notes.length;i++){
            int count=amount/notes[i];
            if(count>0){
                System.out.println(notes[i]+" : " + count);
                total+=count;
                amount-=count*notes[i];
            }
        }
        System.out.println("Total notes used: " + total);
    }
}