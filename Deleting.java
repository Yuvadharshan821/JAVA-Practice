/*import java.util.Scanner;
public class Deleting
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
String str=sc.nextLine();
if(str.length()>1)
{
String result=str.substring(1,str.length()-1);
System.out.println(result);
}
else
{
System.out.println(str);
}
}
}
*/import java.util.Scanner;
public class Deleting{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
String str=sc.nextLine();
if(str.length()>4){
String result=str.substring(2,str.length()-2);
System.out.println(result);
}else{
System.out.println("String too short!");
}
}
}
