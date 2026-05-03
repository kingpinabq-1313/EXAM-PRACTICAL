//Implement Depth First Search to solve Water-Jar problem. 

import java.util.*;

class WaterJugDFS {

    static Set<String> visited = new HashSet<>();

    static void dfs(int x, int y, int jug1, int jug2, int target) {

        // If already visited → stop
        if (visited.contains(x + "," + y))
            return;

        System.out.println("Visited: (" + x + ", " + y + ")");

        // Mark visited
        visited.add(x + "," + y);

        // Check goal
        if (x == target || y == target) {
            System.out.println("Target achieved!");
            return;
        }

        // Fill Jug1
        dfs(jug1, y, jug1, jug2, target);

        // Fill Jug2
        dfs(x, jug2, jug1, jug2, target);

        // Empty Jug1
        dfs(0, y, jug1, jug2, target);

        // Empty Jug2
        dfs(x, 0, jug1, jug2, target);

        // Pour Jug1 → Jug2
        int transfer = Math.min(x, jug2 - y);
        dfs(x - transfer, y + transfer, jug1, jug2, target);

        // Pour Jug2 → Jug1
        transfer = Math.min(y, jug1 - x);
        dfs(x + transfer, y - transfer, jug1, jug2, target);
    }

    public static void main(String[] args) {

        int jug1 = 4;
        int jug2 = 3;
        int target = 2;

        dfs(0, 0, jug1, jug2, target);
    }
}