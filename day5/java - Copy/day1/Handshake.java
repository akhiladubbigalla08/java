import java.util.*;
public class Handshake {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int handshake=0;
      //  int total=((n*(n-1))/2);
      for(int i=1;i<=n;i++){
        handshake+=n-i;
      }
        System.out.println(handshake);
    }
    
}

