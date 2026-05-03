//Implement Breadth First Search to solve Water-Jar problem. 


import java.util.*;

class State {
    int x, y;

    State(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

public class WaterJugBFS {

    static void solve(int jug1, int jug2, int target) {

        Queue<State> q = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        q.add(new State(0, 0));

        while (!q.isEmpty()) {

            State curr = q.poll();
            int x = curr.x;
            int y = curr.y;

            // Skip if already visited
            if (visited.contains(x + "," + y))
                continue;

            System.out.println("Visited: (" + x + ", " + y + ")");

            // Mark visited
            visited.add(x + "," + y);

            // Check goal
            if (x == target || y == target) {
                System.out.println("Target achieved!");
                return;
            }

            // Generate all possible states

            // Fill Jug1
            q.add(new State(jug1, y));

            // Fill Jug2
            q.add(new State(x, jug2));

            // Empty Jug1
            q.add(new State(0, y));

            // Empty Jug2
            q.add(new State(x, 0));

            // Pour Jug1 -> Jug2
            int transfer = Math.min(x, jug2 - y);
            q.add(new State(x - transfer, y + transfer));

            // Pour Jug2 -> Jug1
            transfer = Math.min(y, jug1 - x);
            q.add(new State(x + transfer, y - transfer));
        }

        System.out.println("No solution possible.");
    }

    public static void main(String[] args) {
        int jug1 = 4;
        int jug2 = 3;
        int target = 2;

        solve(jug1, jug2, target);
    }
}