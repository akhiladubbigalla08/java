import java.util.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
class Main {
    String company;
    String model;
    int year;
    public Main(String company,String model,int year){
        this.company=company;
        this.model=model;
        this.year=year;

    }
    public void display(){
        System.out.println(company+" "+model+" "+year);
    }
}
public class Car{
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String company=br.readLine();
        String model=br.readLine();
        int year=Integer.parseInt(br.readLine());
        Main obj=new Main(company,model,year);
        obj.display();

    }
}

    

