import java.util.*;
public class Ternary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
       // System.out.println((marks>90)?'A':'B');
        String grade=
                (m>=90)?"A":
                (m>=80)?"B":
                (m>=70)?"C":
                (m>=60)?"D":
                (m>=50)?"E":
                "FAIL";
        System.out.println("Grade:"+grade);

    }
}
