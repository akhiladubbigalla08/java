import java.util.*;
import java.io.*;
// method overloading  =same methopd name,dif parameters,same claass
class parent{
    void msg(){
        System.out.println("parent");
    }
    void msg(int n){
        System.out.println("one parameter"+n);
    }
    void msg(int n,int n1){
        System.out.println("2 parameters:"+n+" "+n1);
    }
    void msg(String s1,String s2){
        System.out.println("2 stringd:"+s1+" "+s2);
    }
}
public class methodoverl {
    public static void main(String[] args) {
        parent obj=new parent();
        obj.msg();
        obj.msg(8);
        obj.msg(9,10);
        obj.msg("akhi","ak");

        
    }
    
}
