import java.util.*;
public class MultiplucationFactors {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int n=sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            int b=a*i;
            System.out.println(a+ " x "+i+ " = "+b);

        }
    }
    
}
