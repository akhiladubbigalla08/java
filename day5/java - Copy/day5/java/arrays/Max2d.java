        import java.util.*;

public class Max2d {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int arr[][] = new int[rows][cols];

        // input
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

      //  int max = arr[0][0];

        // find maximum
        int sum=0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {   
              /*   if (arr[i]==arr[j]) {
                    max += arr[i][j];*/
                    if(i==j){
                        sum+=arr[i][j];
                    }

                }
                System.out.println(sum);

            }
        }

        //System.out.println("max: " + max);
    }


