//Implement A* Search to solve Maze problem. 


import java.util.*;

class Node {
    int x, y;
    int g, h, f;

    Node(int x, int y, int g, int h) {
        this.x = x;
        this.y = y;
        this.g = g;
        this.h = h;
        this.f = g + h;
    }
}

public class MazeAStar {

    static int n = 4, m = 4;

    // Manhattan Distance Heuristic
    static int heuristic(int x, int y, int goalX, int goalY) {
        return Math.abs(x - goalX) + Math.abs(y - goalY);
    }

    static boolean aStar(int[][] maze) {

        int goalX = n - 1;
        int goalY = m - 1;

        boolean[][] visited = new boolean[n][m];

        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a, b) -> a.f - b.f
        );

        pq.add(new Node(0, 0, 0,
                heuristic(0, 0, goalX, goalY)));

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

                if (newX >= 0 && newY >= 0 &&
                    newX < n && newY < m &&
                    maze[newX][newY] == 1 &&
                    !visited[newX][newY]) {

                    int newG = curr.g + 1;
                    int newH = heuristic(newX, newY, goalX, goalY);

                    pq.add(new Node(newX, newY, newG, newH));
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

        if (aStar(maze))
            System.out.println("Path found!");
        else
            System.out.println("No path found!");
    }
}