import java.io.*;
import java.util.*;
public class concatenate {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        /*StringBuilder sb=new StringBuilder();
        for (int i=1;i<=n;i++){
        sb.append(i);
        }
        System.out.println(sb);*/
        String str="";
        for(int i=1;i<=n;i++){
            str+=i;
        }                                    //more memory waste by using string builder we can save memory
             System.out.println(str);

        }
    }
    

