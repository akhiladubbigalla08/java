import java.util.*;
public class AndXor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        String s=sc.next
        ();
        switch(s){
            case "AND":
                System.out.println(a&b);
                break;
            case "OR":
                System.out.println(a|b);
                break;
            case "XOR":
                System.out.println(a^b);
                break;
            default:
                System.out.println("error");
                break;

            
        }
    }
    
}
