// Implement Depth Limited Search with depth=3 to solve Water-Jar problem. 



import java.util.*;

public class WaterJugDLS {

    static Set<String> visited = new HashSet<>();

    static boolean dls(int x, int y, int jug1, int jug2, int target, int depth, int maxDepth) {

        System.out.println("Depth " + depth + " -> (" + x + ", " + y + ")");

        // Goal check
        if (x == target || y == target) {
            System.out.println("Target achieved!");
            return true;
        }

        // Depth limit reached
        if (depth == maxDepth)
            return false;

        // Mark visited
        visited.add(x + "," + y);

        // Generate all possible moves

        // Fill Jug1
        if (!visited.contains(jug1 + "," + y))
            if (dls(jug1, y, jug1, jug2, target, depth + 1, maxDepth)) return true;

        // Fill Jug2
        if (!visited.contains(x + "," + jug2))
            if (dls(x, jug2, jug1, jug2, target, depth + 1, maxDepth)) return true;

        // Empty Jug1
        if (!visited.contains(0 + "," + y))
            if (dls(0, y, jug1, jug2, target, depth + 1, maxDepth)) return true;

        // Empty Jug2
        if (!visited.contains(x + "," + 0))
            if (dls(x, 0, jug1, jug2, target, depth + 1, maxDepth)) return true;

        // Pour Jug1 → Jug2
        int transfer = Math.min(x, jug2 - y);
        int newX = x - transfer;
        int newY = y + transfer;
        if (!visited.contains(newX + "," + newY))
            if (dls(newX, newY, jug1, jug2, target, depth + 1, maxDepth)) return true;

        // Pour Jug2 → Jug1
        transfer = Math.min(y, jug1 - x);
        newX = x + transfer;
        newY = y - transfer;
        if (!visited.contains(newX + "," + newY))
            if (dls(newX, newY, jug1, jug2, target, depth + 1, maxDepth)) return true;

        return false;
    }

    public static void main(String[] args) {

        int jug1 = 4;
        int jug2 = 3;
        int target = 2;
        int maxDepth = 3;

        boolean result = dls(0, 0, jug1, jug2, target, 0, maxDepth);

        if (!result)
            System.out.println("Target not found within depth limit.");
    }
}