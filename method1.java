import java.util.Scanner;
class parent
{
    Scanner sc=new Scanner(System.in);
    int x=sc.nextInt();
    int y=sc.nextInt();
    void show()
    {
        System.out.println(x+y);
    }
}

class child extends parent 
{ 
    void show() 
    {
        System.out.println(x*y);
    }
}

class main
{
    public static void main(String args[]) 
    {
        child ob = new child();
        ob.show();
    }
}