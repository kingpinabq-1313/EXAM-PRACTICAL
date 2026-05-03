import java.util.*;

class Node {
    int x, y, h;

    Node(int x, int y, int h) {
        this.x = x;
        this.y = y;
        this.h = h;
    }
}

public class MazeBestFS {

    static int n = 4, m = 4;

    // Heuristic: Manhattan Distance
    static int heuristic(int x, int y, int goalX, int goalY) {
        return Math.abs(x - goalX) + Math.abs(y - goalY);
    }

    static boolean bestFirstSearch(int[][] maze) {

        int goalX = n - 1;
        int goalY = m - 1;

        boolean[][] visited = new boolean[n][m];

        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a, b) -> a.h - b.h
        );

        pq.add(new Node(0, 0, heuristic(0, 0, goalX, goalY)));

        while (!pq.isEmpty()) {

            Node curr = pq.poll();
            int x = curr.x;
            int y = curr.y;

            // Goal check
            if (x == goalX && y == goalY) {
                return true;
            }

            if (visited[x][y]) continue;
            visited[x][y] = true;

            // 4 directions
            int[] dx = {-1, 1, 0, 0};
            int[] dy = {0, 0, -1, 1};

            for (int i = 0; i < 4; i++) {
                int newX = x + dx[i];
                int newY = y + dy[i];

                if (newX >= 0 && newY >= 0 && newX < n && newY < m &&
                    maze[newX][newY] == 1 && !visited[newX][newY]) {

                    int h = heuristic(newX, newY, goalX, goalY);
                    pq.add(new Node(newX, newY, h));
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        int[][] maze = {
                {1, 1, 0, 1},
                {0, 1, 1, 0},
                {1, 1, 1, 1},
                {0, 0, 1, 1}
        };

        if (bestFirstSearch(maze))
            System.out.println("Path found!");
        else
            System.out.println("No path found!");
    }
}