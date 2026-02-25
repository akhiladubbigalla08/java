import java.util.*;
public class CalculateDiff {
     public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    String p[]=s.split(":");
    int hr=Integer.parseInt(p[0]);
    int min=Integer.parseInt(p[1]);
    int sec=Integer.parseInt(p[2]);
    int s1=hr*3600+min*60+sec;
     String s3=sc.nextLine();
    String p1[]=s3.split(":");
    int hr1=Integer.parseInt(p1[0]);
    int min1=Integer.parseInt(p1[1]);
    int sec1=Integer.parseInt(p1[2]);
    int s2=hr1*3600+min1*60+sec1;
    int res=(s1-s2);
    System.out.println(res);
}
}
