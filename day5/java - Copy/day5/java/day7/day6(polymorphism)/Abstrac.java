abstract class Parent{
    Parent(){
        System.out.println("parent constrictor");
    }
     abstract void msg1();
     abstract void msg2();
     void check(){
        System.out.println("default method");
     }
    }
abstract class Child extends Parent{
    abstract void msg2();

}
class Third extends Child{
    //here we inherit Abstact class child (which inherit abstact class parent)
    //so here we must implement both classes abstract methods
    void msg(){
        System.out.println("msg method");
    }
    void msg1(){
        System.out.println("method msg1");
    }
    void msg2(){
        System.out.println("method msg2");
    }
}
public class Abstrac {
public static void main(String[] args) {
    //we can't create obj for abstact class 
    Third obj=new Third();
    obj.msg();
    obj.msg1();
    obj.msg2();
}
    
}
