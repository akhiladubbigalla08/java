interface Even{
    int evn(int n);
}
public class Lamda2even {
    public static void main(String[] args) {
        Even obj=n->(n%2==0)?1:0;
        System.out.println(obj.evn(7));
    }
    
}
