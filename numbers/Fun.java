public class Fun {
    public static void main(String[] args) {
        
    
    int n=666;
    int temp=n;
    int sum=0;
    for(int i=1;i<n;i++){
    int digits=n%10;
    sum=sum+digits;
    n/=10;
    }
    System.out.println(sum);
    
}
}
