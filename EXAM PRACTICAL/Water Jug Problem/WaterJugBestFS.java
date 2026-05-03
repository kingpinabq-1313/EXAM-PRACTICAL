//Implement Best First Search to solve Water-Jar problem.


import java.util.*;

class State {
    int x, y;
    int h; // heuristic value

    State(int x, int y, int target) {
        this.x = x;
        this.y = y;
        this.h = Math.min(Math.abs(x - target), Math.abs(y - target));
    }
}

public class WaterJugBestFS {

    static void solve(int jug1, int jug2, int target) {

        PriorityQueue<State> pq = new PriorityQueue<>(Comparator.comparingInt(s -> s.h));
        Set<String> visited = new HashSet<>();

        pq.add(new State(0, 0, target));

        while (!pq.isEmpty()) {

            State curr = pq.poll();
            int x = curr.x;
            int y = curr.y;

            if (visited.contains(x + "," + y))
                continue;

            System.out.println("Visited: (" + x + ", " + y + ") h=" + curr.h);

            visited.add(x + "," + y);

            // Goal check
            if (x == target || y == target) {
                System.out.println("Target achieved!");
                return;
            }

            // Generate next states

            // Fill Jug1
            pq.add(new State(jug1, y, target));

            // Fill Jug2
            pq.add(new State(x, jug2, target));

            // Empty Jug1
            pq.add(new State(0, y, target));

            // Empty Jug2
            pq.add(new State(x, 0, target));

            // Pour Jug1 → Jug2
            int transfer = Math.min(x, jug2 - y);
            pq.add(new State(x - transfer, y + transfer, target));

            // Pour Jug2 → Jug1
            transfer = Math.min(y, jug1 - x);
            pq.add(new State(x + transfer, y - transfer, target));
        }

        System.out.println("No solution found.");
    }

    public static void main(String[] args) {

        int jug1 = 4;
        int jug2 = 3;
        int target = 2;

        solve(jug1, jug2, target);
    }
}