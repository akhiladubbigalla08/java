import java.util.*;
public class greatestFactor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int min=Math.min(a,Math.min(b,c));
        int gcf=0;
        for(int i=0;i<min;i++){
            if(a%i==0 && b%i==0 && c%i==0)
                gcf=i;
        }
        System.out.println(gcf);
    }
}  +
 
        