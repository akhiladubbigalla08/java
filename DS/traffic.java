import java.util.*;
public class traffic {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int month=sc.nextInt();
        float amt=sc.nextFloat();
        int days=sc.nextInt();
        double tot_amt=amt*days;
        if(month==4 || month==5 || month==6 || month==11 || month==12){
             tot_amt*=0.2;
            System.out.printf("%.2f",tot_amt);
        }
            else{
                System.out.println(amt);
            }
    }
    
}
