//Implement A* Search to solve 8-Puzzle problem.


import java.util.*;

class PuzzleNode {
    int[][] state;
    int x, y;
    int g, h, f;
    PuzzleNode parent;

    PuzzleNode(int[][] state, int x, int y, int g, PuzzleNode parent) {
        this.state = new int[3][3];
        for (int i = 0; i < 3; i++)
            this.state[i] = state[i].clone();
        this.x = x;
        this.y = y;
        this.g = g;
        this.h = calculateHeuristic(this.state);
        this.f = g + h;
        this.parent = parent;
    }

    // Manhattan Distance
    static int calculateHeuristic(int[][] state) {
        int distance = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int value = state[i][j];
                if (value != 0) {
                    int targetX = (value - 1) / 3;
                    int targetY = (value - 1) % 3;
                    distance += Math.abs(i - targetX) + Math.abs(j - targetY);
                }
            }
        }
        return distance;
    }
}

public class AStar8Puzzle {

    static int[][] goal = {
        {1,2,3},
        {4,5,6},
        {7,8,0}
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

    public static void aStar(int[][] start, int x, int y) {

        PriorityQueue<PuzzleNode> pq =
            new PriorityQueue<>(Comparator.comparingInt(n -> n.f));

        Set<String> visited = new HashSet<>();

        PuzzleNode root = new PuzzleNode(start, x, y, 0, null);
        pq.add(root);

        int[][] directions = {
            {1,0}, {-1,0}, {0,1}, {0,-1}
        };

        while (!pq.isEmpty()) {
            PuzzleNode current = pq.poll();

            if (isGoal(current.state)) {
                System.out.println("Solution Found:");
                printPath(current);
                return;
            }

            visited.add(stateToString(current.state));

            for (int[] dir : directions) {
                int newX = current.x + dir[0];
                int newY = current.y + dir[1];

                if (newX >= 0 && newX < 3 && newY >= 0 && newY < 3) {

                    int[][] newState = new int[3][3];
                    for (int i = 0; i < 3; i++)
                        newState[i] = current.state[i].clone();

                    // swap blank
                    newState[current.x][current.y] = newState[newX][newY];
                    newState[newX][newY] = 0;

                    String key = stateToString(newState);

                    if (!visited.contains(key)) {
                        pq.add(new PuzzleNode(newState, newX, newY,
                                current.g + 1, current));
                    }
                }
            }
        }

        System.out.println("No solution found.");
    }

    public static void main(String[] args) {

        int[][] start = {
            {1,2,3},
            {4,0,6},
            {7,5,8}
        };

        aStar(start, 1, 1);
    }
}