import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
public class alternate {
    public static void main(String[] args)throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String str=br.readLine();
        StringBuffer sb=new StringBuffer(str);
       
        for(int i=0;i<str.length();i+=2){
            char ch=sb.charAt(i);
            if(Character.isUpperCase(ch))
                sb.setCharAt(i,Character.toLowerCase(ch));
            
            else
                sb.setCharAt(i,Character.toUpperCase(ch));
            }
            System.out.println(sb);
        }
    }



           