import java.util.Scanner;
class first{
    int a;
    String name;
public first(int n,String name){
    a=n;
    this.name=name;
}
}

public class gettinginputs {
   
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int size=sc.nextInt();
        first obj[i]=new first[size];
        System.out.println("end of loop");
        for(int i=0;i<size;i++){
            System.out.println("start of loop");
            int a=sc.nextInt();
            sc.nextLine();
            String name=sc.nextLine();
            obj[i]=new first()

        }
        }
    }
}
    
}
