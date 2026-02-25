import java.util.*;
public class Amicable {         //amicable=(sum(divisors(284))=220) vice versa
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int sum1=0;
        for(int i=1;i<n1;i++){
            if(n1%i==0)
                sum1+=i;
            }
        int n2=sc.nextInt();
        int sum2=0;
        for(int i=1;i<n2;i++){
            if(n2%i==0)
                sum2+=i;
            }
        if((n1==sum2)&&(n2==sum1)){
            System.out.println("amicable");

        }
        else{
            System.out.println("not amicable");
        }
        
    }
}
