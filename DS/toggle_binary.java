import java.util.Scanner;

public class toggle_binary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String binary=Integer.toBinaryString(n);
        String reversed="";
        System.out.println(binary);
        for(int i=binary.length()-1;i>=0;i--){
        reversed+=binary.charAt(i);
        }
            System.out.println(reversed);
        
        int num2=Integer.parseInt(reversed, 2);
        System.out.println(num2);
    }
    
}
