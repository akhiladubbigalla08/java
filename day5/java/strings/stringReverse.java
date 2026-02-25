import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
public class stringReverse {
    public static void main(String[] args)throws IOException{
        //Scanner sc=new Scanner(System.in);
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String str=br.readLine();
         StringBuilder sb=new StringBuilder(str);
         int first=0,last=sb.length()-1;
         while(first<last){
            char temp=sb.charAt(first);
            sb.setCharAt(first,sb.charAt(last));
            sb.setCharAt(last, temp);
            System.out.println("the end");
        first++;
    last--;
}
System.out.println(sb);


        
    }
    
}
