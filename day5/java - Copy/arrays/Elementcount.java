import java.util.*;
public class Elementcount {
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int count=0;
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        
            System.out.print("array:");
            for(int i=0;i<n;i++){
                System.out.print(arr[i]+" ");

        }
        for(int i=0;i<n;i++){
            if(arr[i]>0){
                count+=arr[i];
            }

        
        System.out.println(arr[i]+"->"+count);
        }

    }

}
