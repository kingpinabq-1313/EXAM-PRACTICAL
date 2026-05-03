
// Implement Depth First Search to solve 8-Queens problem.

public class DFS8Queens {

    static int N = 8;
    static int[] board = new int[N]; // board[i] = column of queen in row i

    // Check if safe to place queen
    static boolean isSafe(int row, int col) {
        for (int i = 0; i < row; i++) {
            // Same column or diagonal
            if (board[i] == col || 
                Math.abs(board[i] - col) == Math.abs(i - row)) {
                return false;
            }
        }
        return true;
    }

    // DFS using recursion
    static boolean solveDFS(int row) {

        // All queens placed
        if (row == N) {
            printBoard();
            return true; // return true to stop at first solution
        }

        // Try all columns
        for (int col = 0; col < N; col++) {

            if (isSafe(row, col)) {
                board[row] = col;  // place queen

                if (solveDFS(row + 1)) {
                    return true;
                }

                // Backtrack (not necessary to reset, but good practice)
                board[row] = -1;
            }
        }
        return false;
    }

    // Print board
    static void printBoard() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (board[i] == j)
                    System.out.print("Q ");
                else
                    System.out.print(". ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        // Initialize board
        for (int i = 0; i < N; i++) {
            board[i] = -1;
        }

        solveDFS(0);
    }
}