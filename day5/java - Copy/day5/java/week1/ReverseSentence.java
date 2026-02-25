import java.util.Scanner;
public class ReverseSentence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println("enter :"+s);
        String[] words=s.split(" ");
        String result="";
        for(String word:words){
            String rev="";
           for(int i=word.length()-1;i>=0;i--){
            rev=rev+word.charAt(i);

           } 
           result=result+rev+" ";
        }
        System.out.println(result);
    }
    
}
