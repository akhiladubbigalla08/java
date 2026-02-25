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

class Child extends Parent{
    //if we re extending abstact class to normal,we must implement abstact method ,
    // if it is abstact class no need to implement all menthods
    void msg1(){
        System.out.println("method msg1");
    }
    void msg2(){
        System.out.println("method msg2");
    }
}
public class Abstraction {
public static void main(String[] args) {
    //we can't create obj for abstact class 
    Child obj=new Child();
    obj.msg1();
    obj.msg2();
}
    
}
