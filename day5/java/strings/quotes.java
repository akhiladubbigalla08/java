import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class quotes {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
       /*  String s1=br.readLine();
      //  System.out.println("hello \"all\"");
      System.out.println("hello "+"\" " +str+ "\" ");*/
     /*  String str="hello";
      str=str.concat("all");
      System.out.println(str);*/
      String s1="hello";
      String s2="hello";
      System.out.println(s1==s2);
      System.out.println(s1.equals(s2));
       
}
}
