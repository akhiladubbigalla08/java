import java.util.*;
public class MinMax {
    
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
        int min=arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]<arr[0]){
                min=arr[i];
            }

        }
        System.out.println("\n min:"+min);
        int max=arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("\n max:"+max);
    }
}

