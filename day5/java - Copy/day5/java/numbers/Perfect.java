import java.util.*;
public class Perfect {        //6=divisors(1,2,3)[1+2+3=6]
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();                 //1.divisor find,2.sum of divisors
        int sum=0;                          //3.compare sum==n
        for(int i=1;i<n;i++){
            if(n%i==0){
                sum=sum+i;
            }

        }
            if(n==sum){
                System.out.println("perfect");
            }
            else{
                System.out.println("not perfect");
            }
        }
    }

