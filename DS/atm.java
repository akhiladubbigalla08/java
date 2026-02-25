import java.util.*;
class atm{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int amount=sc.nextInt();//1800
        int n1=amount/500;//3
        System.out.println("500 notes"+n1);
        int rem_n1=amount%500;//300
        int n2=rem_n1/200;//1
        System.out.println("200 notes:"+n2);
        int rem_n2=rem_n1%200;//100
        int n3=rem_n2/100;//1
        System.out.println("100 notes:"+n3);

    }
}