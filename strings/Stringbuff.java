//without using builtin 
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
public class Stringbuff{
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String s1=br.readLine();
        //int n=Integer.parseInt(br.readLine());
        //System.out.println(n+" "+s1);
        int count=0;
        for(char ch:s1.toCharArray())
            count++;
       
        System.out.println(count++);
        
    }
}