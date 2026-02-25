import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class student1{
   private String name;
   private int marks; 

public student1(String name,int marks){
    this.name=name;
    this.marks=marks;
}
public void setMarks(int marks){
    
}
public void getGrade(char grade){
    if(marks>=90){
        System.out.println("a");

    }
    else if(marks>=75){
        System.out.println("b");

    }
    else if(marks>=50){
        System.out.println("c");
    }
    else{
        System.out.println("fail");
    }
}
public void display(String name,int marks,char grade){
    System.out.println("name:"+name);
    System.out.println("marks:"+marks);
    System.out.println("grade:"+grade);
}
}


public class Student {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        
        student1 obj=new student1("akhila",78);
        
    
}
}
