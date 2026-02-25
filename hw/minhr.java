import java.util.Scanner;

public class minhr {
 
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int r1 = sc.nextInt();
        int n = sc.nextInt();
        int r2 = sc.nextInt();
        int tot_min = sc.nextInt();

        int totalCost;

        if (tot_min > n) {
            totalCost = (r1 * n) + r2;
        } else {
            totalCost = r1 * tot_min;
        }

        System.out.println(totalCost);
    }
}
  

