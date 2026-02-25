import java.util.Scanner;
public class N_Queens {
    public static void solve(int[][] board, int row) {
        if (row == N) {
            printBoard(board);
            System.out.println();
            return;
        }

        
        for (int col = 0; col < N; col++) {

            if (isSafe(board, row, col)) {

                board[row][col] = 1;   

                solve(board, row + 1); 

                board[row][col] = 0;   
            }
        }
    }

    
    public static boolean isSafe(int[][] board, int row, int col) {

        
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 1)
                return false;
        }

       
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1)
                return false;
        }

       
        for (int i = row - 1, j = col + 1; i >= 0 && j < N; i--, j++) {
            if (board[i][j] == 1)
                return false;
        }

        return true;
    }

    
    public static void printBoard(int[][] board) {

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (board[i][j] == 1)
                    System.out.print("Q ");
                else
                    System.out.print(". ");
            }
            System.out.println();
        }
    }

    static int N;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();

        int[][] board = new int[N][N];

        solve(board, 0);
    }

    
    
}

