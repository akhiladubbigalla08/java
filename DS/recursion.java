public class recursion {
    static void print(int n){
        if(n==1)
            return;
        System.out.println(n);
        print(n-1);
        System.out.println("finished"+n);
        return;
    }
    public static void main(String[] args){
        print(3);
    }
    
}
