import java.util.*;
import java.math.BigInteger;
public class day1_1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        BigInteger n1=sc.nextBigInteger();
        BigInteger n2=sc.nextBigInteger();
        BigInteger n3=sc.nextBigInteger();
        BigInteger total=n1.add(n2).add(n3);
        System.out.println(total);
    }
}

    
    
    

