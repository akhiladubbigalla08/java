import java.util.*;
public class RemoveDupicates {
    public static void main(String[] args) {

        /*int[] arr={1,2,2,3,4,4,5};
        int n=arr.length;*/
         Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
             arr[i]=sc.nextInt();
            
        }
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
        
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            
            }
        }
        for(int i=0;i<n;i++){
        if(arr[i]!=arr[i+1])
            System.out.print(arr[i]+" ");
    }
}
    
}
