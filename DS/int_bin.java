/*import java.util.Scanner;

public class int_bin{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int bin[]=new int[32];
        int i=0;
        while(n>0){
            bin[i]=n%2; //0101
            n/=2;//0
            i++;//4
        }
        for(int j=i-1;j>=0;j--){
            System.out.println(bin[j]+" ");
        }
    }
}*/
//2..
 import java.util.Scanner;

public class int_bin {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
       String binary=" ";
        while(n>0){
            int remainder=n%2;
            binary=remainder+binary;
            n=n/2;
        }
        System.out.println(binary);


    }
    
}
//3..
/* int num;
String binary=Integer.toBinaryString(num) */
