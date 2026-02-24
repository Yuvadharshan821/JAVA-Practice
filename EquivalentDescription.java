import java.util.*;
public class EquivalentDescription{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter THE GRADE(A-F) : ");
        char grade=sc.next().toUpperCase().charAt(0);
        String Description;
        switch(grade){
            case 'A':
                Description="EXCELLENT";
                break;
            case 'B':
                Description="VERY GOOD";
                break;
            case 'C':
                Description="Good";
                break;
            case 'D':
                Description="Average";
                break;
            case 'E':
                Description="pass";
                break;
            case'F':
                Description="Fail";
                break;
            default:
                Description="INVALID DESCRIPTION";
        }
        System.out.println("THE RESULT DESCRIPTION IS : "+Description);


            

        }
    }