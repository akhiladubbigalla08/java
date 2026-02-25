import java.util.*;
public class Happy {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int happy=0;
       
        String split[]=str.split(" ");
        for(int i =0;i<split.length;i++){
            if(split[i].equals(":)")||split[i].equals("^_^")){
                happy++;
            }
            else if(split[i].equals(">_<")||split[i].equals(":(")){
                happy--;
            }
        }
        System.out.println("Score"+happy);
    }
    
}
