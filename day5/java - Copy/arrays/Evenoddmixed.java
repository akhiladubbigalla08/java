import java.util.*;
public class Evenoddmixed {
  
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        
            System.out.print("array:");
            for(int i=0;i<n;i++){
                System.out.print(a[i]+" ");

        } 
        int ecount=0;
           int ocount=0;

        for(int i=0;i<n;i++){
            if(a[i]%2==0){
                ecount++;
            
            
            }
        else {
               ocount++; 
            
        }
    }
    if(ecount==n){
        System.out.println("even");
    }
    else if(ocount==n){
        System.out.println("even");

    }
        else{
            System.out.println("mixed");
        }
        
        
}
}
