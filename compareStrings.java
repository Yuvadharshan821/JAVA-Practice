import java.util.*;
 class CompareStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        boolean equal=true;
        if(str1.length()!=str2.length()){
            equal=false;
        }else{
            for(int i=0;i<str1.length();i++){
                if(str1.charAt(i)!=str2.charAt(i)){
                    equal=false;
                    break;
                }
            }
        }
        System.out.println(equal);
        sc.close();
    }   
}