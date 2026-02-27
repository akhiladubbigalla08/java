import java.util.*;
class parent{
    int a;
    public parent(int n){
        a=n;
        System.out.println("n submit in parent "+n);
    }
}
class child extends parent{
    public child(int n){
        super(n);
        System.out.println("child");
    }
}
public class super1{
    public static void main(String[] args){
        
        child obj=new child(10);
       
    }

}