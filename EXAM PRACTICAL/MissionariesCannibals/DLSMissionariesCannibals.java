//Implement Depth Limited Search with depth=3 to solve Missionaries and Cannibals problem. 


import java.util.*;

class State {
    int missionaries, cannibals, boat, depth;
    State parent;

    public State(int m, int c, int b, int d, State p) {
        missionaries = m;
        cannibals = c;
        boat = b;
        depth = d;
        parent = p;
    }

    boolean isValid() {
        if (missionaries < 0 || cannibals < 0 || missionaries > 3 || cannibals > 3)
            return false;

        if (missionaries > 0 && missionaries < cannibals)
            return false;

        int mRight = 3 - missionaries;
        int cRight = 3 - cannibals;

        if (mRight > 0 && mRight < cRight)
            return false;

        return true;
    }

    boolean isGoal() {
        return missionaries == 0 && cannibals == 0 && boat == 1;
    }

    List<State> getNextStates() {
        List<State> next = new ArrayList<>();

        int[][] moves = {
            {1,0}, {2,0}, {0,1}, {0,2}, {1,1}
        };

        for (int[] move : moves) {
            int m = move[0];
            int c = move[1];

            State newState;

            if (boat == 0)
                newState = new State(missionaries - m, cannibals - c, 1, depth + 1, this);
            else
                newState = new State(missionaries + m, cannibals + c, 0, depth + 1, this);

            if (newState.isValid())
                next.add(newState);
        }

        return next;
    }

    @Override
    public boolean equals(Object o) {
        State s = (State) o;
        return missionaries == s.missionaries &&
               cannibals == s.cannibals &&
               boat == s.boat;
    }

    @Override
    public int hashCode() {
        return Objects.hash(missionaries, cannibals, boat);
    }
}

public class DLSMissionariesCannibals {

    static final int LIMIT = 3;

    //  DLS FUNCTION
    public static void dls() {
        State start = new State(3, 3, 0, 0, null);

        Stack<State> stack = new Stack<>();
        Set<State> visited = new HashSet<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            State current = stack.pop();

            if (current.isGoal()) {
                printSolution(current);
                return;
            }

            // Apply depth limit
            if (current.depth < LIMIT) {
                for (State next : current.getNextStates()) {
                    if (!visited.contains(next)) {
                        stack.push(next);
                        visited.add(next);
                    }
                }
            }
        }

        System.out.println("No Solution Found within depth " + LIMIT);
    }

    // Print path
    public static void printSolution(State goal) {
        Stack<State> path = new Stack<>();

        while (goal != null) {
            path.push(goal);
            goal = goal.parent;
        }

        while (!path.isEmpty()) {
            State s = path.pop();
            System.out.println("(" + s.missionaries + ", " +
                               s.cannibals + ", " +
                               (s.boat == 0 ? "Left" : "Right") +
                               ", Depth=" + s.depth + ")");
        }
    }

    // MAIN FUNCTION
    public static void main(String[] args) {
        dls();
    }
}
