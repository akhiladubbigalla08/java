import java.util.*;
class Animal{
    public void speak(){
        System.out.println("Animal makes sound");
    }
}
class Dog extends Animal{
    public void speak(){
        super.speak();
        System.out.println("dog makes sound");
    }
}
public class a1{
    public static void main(String[] args) {
        Dog obj=new Dog();
        obj.speak();
        
    }
}