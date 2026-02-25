import java.util.*;
class account{
    String name;
    int amount;
    public account(String name,int amount){
        this.name=name;
        this.amount=amount;
        System.out.println("account");
    }
    public void display(){
        System.out.println("name:"+name);
        System.out.println("amount:"+amount);
    }
}

class savings extends account{
    public savings(String name,int amount){
        super(name,amount);
        System.out.println("savings");
    
    display();

}
}
class current extends account{
    public current(String name,int amount){
        super(name,amount);
        System.out.println("current");
    
    display();

}
}
public class bank {
    public static void main(String[] args) {
        savings s=new savings("akhila",1000);
        current c=new current("raghu",20000);
        s.display();
        c.display();
    }
    
}
