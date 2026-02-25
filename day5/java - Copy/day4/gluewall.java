import java.util.*;
public class gluewall {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int d=sc.nextInt();
        
        int n=sc.nextInt();
        int max=0,index=0,greater=0;
        for(int i=0;i<n;i++){
            int h=sc.nextInt();
            if(h>=max && h<=d){
                if(h==max){
                    continue;
                }
                max=h;
                index=i;
            }
            if(h>d)
                greater++;

        }
        if(greater==n){
            System.out.println("Retreat");
        
        System.exit(0);
        }
        System.out.println(index);
        sc.close();
    }
}
    

  