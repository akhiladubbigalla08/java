import java.util.*;
public class Spyno {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int sum=0;
        int prod=1;

        while (temp > 0) {
            int digit = temp % 10;
            sum += digit;
            prod *= digit;
            temp /= 10;
        }
        if(sum==prod){
            System.out.println("spy number");
        }
        else{
            System.out.println("Not a spy");
        }
    }
    
}

    

