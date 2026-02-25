import java.util.*;
public class magicsq {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        int[][] arr=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
            arr[i][j]=sc.nextInt();          
        } 
    }
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]);
              }
            System.out.println();

}
int fsum=0;
for(int i=0;i<n;i++){
fsum+=arr[0][i];
}
System.out.println("firstrow sum"+rsum);
for(int i=1;i<n;i++){
    int rowsum=0;
}
    }
}
