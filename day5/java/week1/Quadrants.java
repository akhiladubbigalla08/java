import java.util.*;
public class Quadrants {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x1=sc.nextInt();
        int x2=sc.nextInt();
        if(x1==0&&x2==0)
        {
            System.out.println("Origin");
        }
        else if((x1>0) && (x2>0)){
            System.out.println("Q1");
        }
        else if((x1>0) && (x2<0)){
            System.out.println("Q2");
        }
        else if((x1<0) && (x2<0)){
            System.out.println("Q3");
        }
        else if((x1<0) && (x2>0)){
            System.out.println("Q4");
        }
    }
    
}
