//Implement Breadth First Search to solve 8-Puzzle problem.

import java.util.*;

class PuzzleNode {
    int[][] state;
    int x, y; // position of blank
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

public class BFS8Puzzle {

    static int[][] goal = {
        {1, 2, 3},
        {4, 5, 6},
        {7, 8, 0}
    };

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

    public static void bfs(int[][] start, int x, int y) {

        Queue<PuzzleNode> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        PuzzleNode root = new PuzzleNode(start, x, y, null);
        queue.add(root);
        visited.add(stateToString(start));

        int[][] directions = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1}
        };

        while (!queue.isEmpty()) {
            PuzzleNode current = queue.poll();

            if (isGoal(current.state)) {
                System.out.println("Solution Found:");
                printPath(current);
                return;
            }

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
                        visited.add(key);
                        queue.add(new PuzzleNode(newState, newX, newY, current));
                    }
                }
            }
        }

        System.out.println("No solution exists.");
    }

    public static void main(String[] args) {
        int[][] start = {
            {1, 2, 3},
            {4, 0, 6},
            {7, 5, 8}
        };

        bfs(start, 1, 1); // blank at (1,1)
    }
}