public class fib_T_d {
    static int x=5;
    static int arr[]=new int[x+1];
    //top down approach
    static int fib(int n){
        if(n<=1)
            return n;
        arr[n]=fib(n-1)+fib(n-2);
        return arr[n];
    }
    public static void main(String[] args) {
        System.out.println(fib(5));
    }

    
}
