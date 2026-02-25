//when abstraction is there why interface??
//more secure and leinient 
//abstaction(partial abstraction)
//interface will give fully abstraction 
import java.util.*;    //interface-interface=extends.//interface-class=implements
 interface A {
    int a=10;  //shall we acces this a??? //it automatically convert to public 
                //by default it will be public,static ,final
    void msg();      //it is like abstract method by default
    void msg1();

    default void check(){  //default and static it will accept
        System.out.println("hello");//protected method is not allowed in interface
    }
}                     //interface can't initialise consturctor//public,static final only accepts
 interface B extends A{
    void msg2();
 }
 class Third implements A{
    public void msg(){
        System.out.println("msg is executed");
    }
    public void msg1(){
        System.out.println("msg1");
    }
 }
public class Interface {
    public static void main(String[] args) {
        Third obj=new Third();
        obj.msg();
        obj.msg1();
        obj.msg();
        obj.check();
        System.out.println(A.a);   //with help of interface and obj we can access variable
        System.out.println(obj.a);
    }
}
