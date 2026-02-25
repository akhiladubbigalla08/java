import java.util.*;
public class Amstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
       
        int sum = 0;
        int digits = 0;

        // count number of digits
        int t = n;
        while (t > 0) {
            digits++;
            t /= 10;
        }

        // calculate Armstrong sum
        t = n;
        while (t > 0) {
            int r = t % 10;
            sum += Math.pow(r, digits);
            t /= 10;
        }

        // check Armstrong
        if (sum == temp) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }
    }

    }
    

