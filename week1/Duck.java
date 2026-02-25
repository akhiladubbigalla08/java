import java.util.*;
public class Duck {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
p
      /*   String n = sc.next();

        if (n.charAt(0) != '0' && n.contains("0")) {
            System.out.println("Duck number");
        } else {
            System.out.println("Not a Duck number");
        }*/
       int n = sc.nextInt();

        int temp = n;
        boolean isDuck = false;

        while (temp > 0) {
            int digit = temp % 10;
            temp /= 10;
            if (digit == 0) {
                isDuck = true;
                break;
            }
            
        }

        if (isDuck) {
            System.out.println("Duck number");
        } else {
            System.out.println("Not a Duck number");
        }
    }
}
