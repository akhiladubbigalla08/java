import java.util.*;
import java.io.*;
// method overriding  =same method name and same parameters in different class
class parent{
    void msg(){
        System.out.println("parent class");
    }
}
   class Child extends parent{
    void msg(){
        System.out.println("child class");
    }
}
public class methodoverrid {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Child obj=new Child();
        obj.msg();
    }
}
 

