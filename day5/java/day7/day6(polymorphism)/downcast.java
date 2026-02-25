//downcast
//with the help of child obj we are access 
 
import java.util.*;
import java.io.*;
class parent{
    void msg(){
    System.out.println("parent class");
    }
}
   class Child extends parent{
    void cmsg(){ //void msg() method overriding
        System.out.println("child class");
    }
}
    public class downcast{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        parent obj=new Child(); //upcast
        if(obj instanceof Child){  //checking if the obj is child class object or not
            Child obj1=(Child) obj; //downcast happening here
            //previously obj only refers to parent methods,now we are converting the child obj
            //to refer both parent and child methods ,known as downcasting. 
            System.out.println("downcast starts");
            obj1.msg();
            obj1.cmsg();//obj.msg(); //overriding child only executes
        }
    }
}
//if there is situation of override child cass only executes asusual.
       


        

        

         
    



    
