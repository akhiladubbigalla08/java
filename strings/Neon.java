import java.util.*;
public class Neon {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long sq=n*n;
        System.out.println("sq:"+sq);
        int sum=0;
        while(sq>0){
            sum+=sq%10;
            sq/=10;
            
        }
        if(sum==n){
            System.out.println("Neon number");
        }
        else{
            System.out.println("Not a neon no");
        }
    }
    
}
