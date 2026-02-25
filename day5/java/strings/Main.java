import java.util.*;
class first{
    int a;
    String name;
public first(int n,String name){
    a=n;
    this.name=name;
}
}
  public class Main{
 int a=10;
    public static void main(String[] args) {
        
        first ob[]={new first(10,"A"),new first(20,"B")};
        System.out.println(ob[0].a+" "+ob[0].name);
        System.out.println(ob[1].a+" "+ob[1].name);

        }
}
