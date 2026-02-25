import java.util.*;
public class SwapAdjacent {
    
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
        int temp;
        System.out.println("\n Array after swapping:");
        for(int i=0;i<n-1;i+=2){ //1 2 3 4
            temp=arr[i];          // temp=a[0]=1
            arr[i]=arr[i+1];       //a[0]=2
            arr[i+1]=temp;         //a[1]=1
        }
        for(int i=0;i<n;i++){
        System.out.print(arr[i]+" ");
    
}
}
}


