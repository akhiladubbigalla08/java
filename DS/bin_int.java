import java.util.*;

public class bin_int {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String bin=sc.nextLine();
        int pow=0,dec=0;
        for(int i=bin.length()-1;i>=0;i--)
        {
            char ch=bin.charAt(i);
            if(ch=='1'){
            dec+=Math.pow(2,pow);
        }
        pow++;
    }
    System.out.println(dec);
    
}
}
/*int n=sc.nextInt();
int decimal=0,power=0;
while(n>0){
int digit=n%10;
decimal+=digit*Math.power(2,power);
n/=10;
power++;
}
System.out.println(decimal); */
//String n=sc.nextInt();
//System.out.println(Integer.parseInt(n,2));
