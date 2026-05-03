// Implement Depth Limited Search with depth=3 to solve 8-Puzzle problem. 


import java.util.*;

class PuzzleNode {
    int[][] state;
    int x, y;
    PuzzleNode parent;

    PuzzleNode(int[][] state, int x, int y, PuzzleNode parent) {
        this.state = new int[3][3];
        for (int i = 0; i < 3; i++)
            this.state[i] = state[i].clone();
        this.x = x;
        this.y = y;
        this.parent = parent;
    }
}

public class DLS8Puzzle {

    static int[][] goal = {
        {1, 2, 3},
        {4, 5, 6},
        {7, 8, 0}
    };

    static boolean found = false;
    static Set<String> visited = new HashSet<>();

    static boolean isGoal(int[][] state) {
        return Arrays.deepEquals(state, goal);
    }

    static String stateToString(int[][] state) {
        StringBuilder sb = new StringBuilder();
        for (int[] row : state)
            for (int val : row)
                sb.append(val);
        return sb.toString();
    }

    static void printPath(PuzzleNode node) {
        if (node == null) return;
        printPath(node.parent);
        printState(node.state);
        System.out.println();
    }

    static void printState(int[][] state) {
        for (int[] row : state) {
            for (int val : row)
                System.out.print(val + " ");
            System.out.println();
        }
    }

    // 🔥 Depth Limited Search
    static void dls(PuzzleNode current, int depth) {

        if (found) return;

        // Goal test
        if (isGoal(current.state)) {
            System.out.println("Solution Found:");
            printPath(current);
            found = true;
            return;
        }

        // Depth limit reached
        if (depth == 0) return;

        visited.add(stateToString(current.state));

        int[][] directions = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1}
        };

        for (int[] dir : directions) {
            int newX = current.x + dir[0];
            int newY = current.y + dir[1];

            if (newX >= 0 && newX < 3 && newY >= 0 && newY < 3) {

                int[][] newState = new int[3][3];
                for (int i = 0; i < 3; i++)
                    newState[i] = current.state[i].clone();

                // Swap blank
                newState[current.x][current.y] = newState[newX][newY];
                newState[newX][newY] = 0;

                String key = stateToString(newState);

                if (!visited.contains(key)) {
                    PuzzleNode child = new PuzzleNode(newState, newX, newY, current);
                    dls(child, depth - 1);  //  recursive with reduced depth
                }
            }
        }
    }

    public static void main(String[] args) {

        int[][] start = {
            {1, 2, 3},
            {4, 0, 6},
            {7, 5, 8}
        };

        PuzzleNode root = new PuzzleNode(start, 1, 1, null);

        int depthLimit = 3;
        dls(root, depthLimit);

        if (!found) {
            System.out.println("No solution within depth " + depthLimit);
        }
    }
}