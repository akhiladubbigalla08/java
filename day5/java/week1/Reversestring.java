
import java.util.Scanner;
class Reversestring{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println("enter String:"+s);
       // String rev=new StringBuilder(s).reverse().toString();
       String rev="";
       for(int i=s.length()-1;i>=0;i--){
        rev+=s.charAt(i);
       }
        System.out.println(rev);
    }
}