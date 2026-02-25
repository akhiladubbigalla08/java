import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
public class toggle {


    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String s1=br.readLine();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s1.length();i++ ){
            char ch=s1.charAt(i);
            if(Character.isUpperCase(ch))
                sb.append(Character.toLowerCase(ch));
            else
                sb.append(Character.toUpperCase(ch));
        }
        System.out.println(sb.toString());
    }
}
