import java.util.*;
public class WhileLoop {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int steps=0;
        while(n!=1){
            if(n%2==0){
                n=n/2;
                System.out.println("result:"+n);
            }
           else{
                n=3*n+1;
                System.out.println("result:"+n);
            }
               steps++;

        }
            System.out.println("steps:"+steps);
        }
}
