/* class fibb{
    
    public int fib(int n){
        if(n<=1){
            return n;
        }
        return fib(n-1)+fib(n-2);
    }
    public static void main(String[] args){
        fibb obj=new fibb();
        System.out.println(fib.obj(6));
    }
}
*/


// dynamic programming is a problem solving technique used to solve 
// complex problem by  breaking them into smaller overlapping sub problems
//storing their results to avoid repeated work

//bottom up approach 


class fib_dp{      //O(n)
 static int fib(int x){
    int[] arr=new int[x+1];
    arr[0]=0;
    arr[1]=1;
    for(int i=2;i<=x;i++){
        arr[i]=arr[i-1]+arr[i-2];
    }
return arr[x];
}
public static void main(String[] args){
    System.out.println(fib(4));
}
}