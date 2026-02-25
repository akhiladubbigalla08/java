import java.util.*; 
public class Numberofdigits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       /*  String a=sc.nextLine();
        int n=a.length();
        System.out.println(n);*/
         int num = sc.nextInt();

        int count = 0;

        if (num == 0) {
            count = 1;
        } else {
            while (num != 0) {
                count++;
                num = num / 10;
            }
        }

        System.out.println("Number of digits: " + count);
    }
}
