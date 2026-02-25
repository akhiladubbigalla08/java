import java.util.*;
public class RailSwitch {
        public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int choice =sc.nextInt();
        switch(choice){
        case 1:
            System.out.println("sum:"+(a+b));
            break;
        case 2:
            System.out.println("sub:"+(a-b));
            break;
        case 3:
            System.out.println("mul:"+(a*b));
            break;
        case 4:
            System.out.println("div:"+(a/b));
            break;
            default:
                System.out.println("error");
        }


    }
    
}

}
