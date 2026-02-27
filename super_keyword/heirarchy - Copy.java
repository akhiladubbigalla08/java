import java.util.*;
import java.util.Scanner;
class parent{
    int a;
    public parent(int n)
    {
        a=n;
        System.out.println("parent");
    }
    void msg(){
        System.out.println("method");
    }
}
class child extends parent{
    public child(int n){
        super(n);
        System.out.println("child");
        System.out.println(a);
    }
}
class second extends parent{
    public second(int n){
        super(n);
        System.out.println("second");
        System.out.println(a);
    msg();
}
}
public class heirarchy {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
       child obj=new child(10);
       second obj1=new second(20);
    }
    
}
