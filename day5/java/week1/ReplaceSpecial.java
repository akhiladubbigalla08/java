import java.util.*;
public class ReplaceSpecial {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String s1=s.replaceAll("[^a-zA-Z0-9]","");
        System.out.println(s1);
    }
    
}
