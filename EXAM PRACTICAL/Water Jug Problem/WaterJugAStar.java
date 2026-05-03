// Implement A* Search to solve Water-Jar problem. 

import java.util.*;

class State {
    int x, y;
    int g, h, f;

    State(int x, int y, int g, int target) {
        this.x = x;
        this.y = y;
        this.g = g;
        this.h = Math.min(Math.abs(x - target), Math.abs(y - target));
        this.f = g + h;
    }
}

public class WaterJugAStar {

    static void solve(int jug1, int jug2, int target) {

        PriorityQueue<State> pq = new PriorityQueue<>(Comparator.comparingInt(s -> s.f));
        Set<String> visited = new HashSet<>();

        pq.add(new State(0, 0, 0, target));

        while (!pq.isEmpty()) {

            State curr = pq.poll();
            int x = curr.x;
            int y = curr.y;

            if (visited.contains(x + "," + y))
                continue;

            System.out.println("Visited: (" + x + ", " + y + ") g=" + curr.g + " h=" + curr.h + " f=" + curr.f);

            visited.add(x + "," + y);

            // Goal check
            if (x == target || y == target) {
                System.out.println("Target achieved!");
                return;
            }

            int g = curr.g + 1;

            // Fill Jug1
            pq.add(new State(jug1, y, g, target));

            // Fill Jug2
            pq.add(new State(x, jug2, g, target));

            // Empty Jug1
            pq.add(new State(0, y, g, target));

            // Empty Jug2
            pq.add(new State(x, 0, g, target));

            // Pour Jug1 → Jug2
            int transfer = Math.min(x, jug2 - y);
            pq.add(new State(x - transfer, y + transfer, g, target));

            // Pour Jug2 → Jug1
            transfer = Math.min(y, jug1 - x);
            pq.add(new State(x + transfer, y - transfer, g, target));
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