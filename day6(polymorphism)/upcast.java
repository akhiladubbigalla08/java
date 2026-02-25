//upcast/dynamic dispactch or dynamic binding
//with the help of child obj we are access 
 
import java.util.*;
import java.io.*;
class parent{
    void msg(){
    System.out.println("parent class");
    }
}
   class Child extends parent{
    void cmsg(){
        System.out.println("child class");
    }
}
    public class  upcast {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        parent obj=new Child();   //upcasting happen here
        //object is child object with this we can only access parent methods we cannot acces child methods
        obj.msg();//calling parent method with child object
       // obj.cmsg(); //even though it is child object we cannot access
    }
}
        

        

         
    

