 //Implement Breadth First Search to solve 8-Queens problem. 


 import java.util.*;

class State {
    int[] board; // board[i] = column of queen in row i
    int row;

    State(int[] board, int row) {
        this.board = board.clone();
        this.row = row;
    }
}

public class BFS8Queens {

    static int N = 8;

    // Check if placing queen is safe
    static boolean isSafe(int[] board, int row, int col) {
        for (int i = 0; i < row; i++) {
            // Same column or diagonal
            if (board[i] == col || 
                Math.abs(board[i] - col) == Math.abs(i - row)) {
                return false;
            }
        }
        return true;
    }

    // BFS Algorithm
    static void solveBFS() {
        Queue<State> queue = new LinkedList<>();

        queue.add(new State(new int[N], 0));

        while (!queue.isEmpty()) {
            State current = queue.poll();

            // If all queens placed
            if (current.row == N) {
                printBoard(current.board);
                return; // prints first solution
            }

            // Try placing queen in all columns
            for (int col = 0; col < N; col++) {
                if (isSafe(current.board, current.row, col)) {
                    current.board[current.row] = col;
                    queue.add(new State(current.board, current.row + 1));
                }
            }
        }
    }

    // Print solution
    static void printBoard(int[] board) {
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
        solveBFS();
    }
}