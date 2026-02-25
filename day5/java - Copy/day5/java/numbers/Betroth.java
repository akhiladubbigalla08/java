import java.util.*;
public class Betroth {
    //betrth is sum of perfect divisors of A=B+1
    //and sum of perfect divisors of B=A+1
        public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
         int b=sc.nextInt(); 
        int counta=0;
        int countb=0;
        for(int i=1;i<a;i++){
            if(a%i==0){
                counta+=i;
            }}
        for(int j=1;j<b;j++){
            if(b%j==0){
                countb+=j;
            }  
        }
            System.out.println(" a sum="+counta);
            System.out.println("b sum"+countb);
                        if(counta==b+1 && countb==a+1){
                System.out.println("betrothed number");
            }
            else{
                System.out.println("not betroth no.");
            }

        
        
    }
    
}

    

