import java.util.*;
public class day1_2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String name=sc.nextLine();
        double price=sc.nextDouble();
        int quantity=sc.nextInt();
        System.out.printf("%-15s:%s\n","prodect name",name);
        System.out.printf("%-15s :%.2f\n","price",price);
        System.out.printf("%-15s :%d","quantity",quantity);

    }
    
}
