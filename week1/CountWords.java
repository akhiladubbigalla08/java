import java.util.Scanner;
public class CountWords {
        public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         String s=sc.nextLine();
        System.out.println("enter :"+s);
        /*String[] words=s.split(" ");
        int count=0;
        for(String word:words){
          count=word.length();  // if there is a letter like char(a) it wont count
           
        }*/
       int count=s.trim().split("\s+").length;
        System.out.println(count);

    }
    
}

