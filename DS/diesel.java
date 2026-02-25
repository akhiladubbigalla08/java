import java.util.*;
public class diesel {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no.of liters to fill tank: ");
        float fuel=sc.nextFloat();
         System.out.println("distance covered: ");
        float distance=sc.nextFloat();
       
        float litkm=(fuel/distance)*100;
        System.out.printf("lit/100km :%.2f\n",litkm);
        float miles=distance*0.6214f;
        float gallons=fuel*0.2642f;
        float miles_gallons=miles/gallons;
        System.out.printf("miles/gallon:%.2f",miles_gallons);

    }
    
}
