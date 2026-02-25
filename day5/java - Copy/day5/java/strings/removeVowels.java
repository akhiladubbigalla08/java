import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
public class removeVowels {
  public static void main(String[] args)throws IOException {
   // Scanner sc=new Scanner(System.in);
    BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
    String str=br.readLine();
    StringBuffer sb=new StringBuffer(str);
    String result=" ";
    for(int i=0;i<str.length()
      ;;;/;i++){
        char c=str.charAt(i);
        if(c!='a' && c!='e' && c!='i'&& c!='o' && c!='A' && c!='E' && c!='I' && c!='O' && c!='U'){
            result+=c;
        }

    }
    System.out.println(result);

  }  
}
