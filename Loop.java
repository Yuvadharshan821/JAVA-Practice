public class Loop
{
    public static void main(String args[])
    {
        System.out.println("Divisible by 3:");
        for(int i=1;i<=100;i++)
        {
            if(i%3==0)
            {
                System.out.print(i);
                System.out.print(",");
            }
        }
        System.out.println("\nDivisible by 6:");
        for(int i=1;i<=100;i++)
        {
            if(i%6==0){
                System.out.print(i);
                System.out.print(",");
            }
        }
    }
}