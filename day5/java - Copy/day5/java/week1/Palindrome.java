import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println("enter String:"+s);
        String rev=new StringBuilder(s).reverse().toString();
        if(s==rev){
            System.out.println("palindrome");
        }
        else{
            System.out.println("nots a palindrome");
        }
    }
    
}
