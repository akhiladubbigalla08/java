import java.util.Scanner;
public class Swapping {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
       /* int temp;
        temp=a;   //1.method
        a=b;
        b=temp;*/
        
        /*a=a+b;
        b=a-b;   //2.method
        a=a-b;*/

        a=a^b;
        b=a^b;  //3.method(XOR operation)
        a=a^b;
        System.out.println("a:"+a+" b:"+b);
    }
}
