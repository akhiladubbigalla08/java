import java.util.*;
public class ArrayCreation {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        
            System.out.print("array:");
            for(int i=0;i<n;i++){
                System.out.print(arr[i]+" ");

        }
        /*for(int i=0;i<n;i++){
            sum+=arr[i];                      //sum
        }
             System.out.println("\n sum: "+sum);*/
    
        
        int Ecount=0;
        int Ocount=0;
        
        
        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
                Ecount++;

            }}
           System.out.println("\n EVEN COUNT:" +Ecount);
        
        for(int i=0;i<n;i++){
            if((arr[i]%2)!=0){
                Ocount++;

            }
        }
        System.out.println("ODD COUNT:"+Ocount);
     
           
        }
    }

