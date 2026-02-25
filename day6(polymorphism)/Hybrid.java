//2 or more inheritance happen it is=hybrid
import java.util.*;
interface A{
    void one();
}
interface B{
    void two();
}
class Parent{
    void parent(){
        System.out.println("parent class ");
    }
}
class Child extends Parent implements A,B{   //single inheritance and multi
public void one(){
    System.out.println("one");
}
 public void two(){
    System.out.println("two");
}
}
public class Hybrid {
    public static void main(String[] args) {
        Child obj=new Child();
        obj.one();
        obj.two();
        obj.parent();
        
    }
    
}
