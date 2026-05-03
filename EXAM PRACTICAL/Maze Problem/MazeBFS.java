// Implement Breadth First Search to solve Maze problem. 

import java.util.*;

class Node {
    int x, y, dist;

    Node(int x, int y, int dist) {
        this.x = x;
        this.y = y;
        this.dist = dist;
    }
}

public class MazeBFS {

    static int bfs(int[][] maze, int n, int m) {

        // Directions: up, down, left, right
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        boolean[][] visited = new boolean[n][m];

        Queue<Node> q = new LinkedList<>();

        // Start from (0,0)
        if (maze[0][0] == 0) return -1;

        q.add(new Node(0, 0, 0));
        visited[0][0] = true;

        while (!q.isEmpty()) {
            Node curr = q.poll();

            int x = curr.x;
            int y = curr.y;
            int dist = curr.dist;

            // Destination reached
            if (x == n - 1 && y == m - 1) {
                return dist;
            }

            // Explore 4 directions
            for (int i = 0; i < 4; i++) {
                int newX = x + dx[i];
                int newY = y + dy[i];

                // Check valid move
                if (newX >= 0 && newY >= 0 && newX < n && newY < m &&
                        maze[newX][newY] == 1 && !visited[newX][newY]) {

                    visited[newX][newY] = true;
                    q.add(new Node(newX, newY, dist + 1));
                }
            }
        }

        return -1; // No path found
    }

    public static void main(String[] args) {

        int[][] maze = {
                {1, 1, 0, 1},
                {0, 1, 1, 0},
                {1, 1, 1, 1},
                {0, 0, 1, 1}
        };

        int n = maze.length;
        int m = maze[0].length;

        int result = bfs(maze, n, m);

        if (result != -1)
            System.out.println("Shortest path length: " + result);
        else
            System.out.println("No path found");
    }
}