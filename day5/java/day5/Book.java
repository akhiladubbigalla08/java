import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class book1
{
    String title;
    String author;
    public book1(String title,String author){
        this.title=title;
        this.author=author;
    }
    public book1(String title){
        this.title=title;
        author="unknown";

    }
    public void display(){
        System.out.println(title+" "+author);
    }
}
public class Book {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String title=br.readLine();
        String author=br.readLine();
        book1 obj=new book1(title,author);
        String title2=br.readLine();
        book1 obj2=new book1(title);
        obj.display();
        obj2.display();
    }
}


    

