//  Implement Depth Limited Search with depth=3 to solve 8-Queens problem.


public class DLS8Queens {

    static int N = 8;
    static int LIMIT = 3; // depth limit
    static int[] board = new int[N];

    // Check if safe
    static boolean isSafe(int row, int col) {
        for (int i = 0; i < row; i++) {
            if (board[i] == col ||
                Math.abs(board[i] - col) == Math.abs(i - row)) {
                return false;
            }
        }
        return true;
    }

    // Depth Limited Search
    static void solveDLS(int row) {

        // Stop at depth limit
        if (row == LIMIT) {
            printBoard(row);
            return;
        }

        // Try all columns
        for (int col = 0; col < N; col++) {

            if (isSafe(row, col)) {
                board[row] = col;

                solveDLS(row + 1);

                // Backtrack
                board[row] = -1;
            }
        }
    }

    // Print partial board
    static void printBoard(int rowsFilled) {
        System.out.println("Partial Solution (Depth = " + LIMIT + "):");

        for (int i = 0; i < rowsFilled; i++) {
            for (int j = 0; j < N; j++) {
                if (board[i] == j)
                    System.out.print("Q ");
                else
                    System.out.print(". ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // Initialize board
        for (int i = 0; i < N; i++) {
            board[i] = -1;
        }

        solveDLS(0);
    }
}