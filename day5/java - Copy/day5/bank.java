
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class bank1
{
    private double balance;
    public bank1(double balance){
        this.balance=balance;
    }
    public void deposit(double amount){
        if(amount>=0){
            balance+=amount;
        
        System.out.println(amount+"amount deposited.balanmce is"+balance);
    }
    else{
        System.out.println("enter valid amount");
    }
}
    public void withdraw(double amount){
        if(amount<0){
            System.out.println("enter valis amount");
            return;
        }
        if(amount<=balance){
             balance-=amount;
             System.out.println(amount+"amount withdrawed.balance is "+balance);

        }
        else{
            
        
        System.out.println("insufficient balance");
}
    }
public double getBalance(){
    return balance;
}
}
public class bank {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        
        bank1 obj=new bank1(5000.00);
        obj.deposit(2000.00);
        obj.withdraw(1000.00);

        System.out.println(obj.getBalance()+"current balance");

    }
}



    


    

