// Implement A* Search to solve 8-Queens problem. 



import java.util.*;

class State {
    int[] board;
    int row;
    int g; // cost so far
    int h; // heuristic
    int f; // total cost

    State(int[] board, int row) {
        this.board = board.clone();
        this.row = row;
        this.g = row;
        this.h = calculateHeuristic();
        this.f = g + h;
    }

    // Heuristic: number of conflicts
    int calculateHeuristic() {
        int conflicts = 0;

        for (int i = 0; i < row; i++) {
            for (int j = i + 1; j < row; j++) {
                if (board[i] == board[j] ||
                    Math.abs(board[i] - board[j]) == Math.abs(i - j)) {
                    conflicts++;
                }
            }
        }
        return conflicts;
    }
}

public class AStar8Queens {

    static int N = 8;

    static void solve() {

        PriorityQueue<State> pq = new PriorityQueue<>(
            Comparator.comparingInt(s -> s.f)
        );

        pq.add(new State(new int[N], 0));

        while (!pq.isEmpty()) {

            State current = pq.poll();

            // Goal state
            if (current.row == N && current.h == 0) {
                printBoard(current.board);
                return;
            }

            // Expand next row
            if (current.row < N) {
                for (int col = 0; col < N; col++) {
                    int[] newBoard = current.board.clone();
                    newBoard[current.row] = col;

                    State next = new State(newBoard, current.row + 1);
                    pq.add(next);
                }
            }
        }

        System.out.println("No solution found");
    }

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
        solve();
    }
}