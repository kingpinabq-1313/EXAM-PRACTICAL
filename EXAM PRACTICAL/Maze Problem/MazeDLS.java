// Implement Depth Limited Search with depth=3 to solve Maze problem. 


public class MazeDLS {

    static int n = 4, m = 4;
    static int LIMIT = 3;

    static boolean dls(int[][] maze, int x, int y, boolean[][] visited, int depth) {

        // Boundary + validity check
        if (x < 0 || y < 0 || x >= n || y >= m ||
            maze[x][y] == 0 || visited[x][y]) {
            return false;
        }

        // Depth limit check
        if (depth > LIMIT) {
            return false;
        }

        // Goal check
        if (x == n - 1 && y == m - 1) {
            return true;
        }

        // Mark visited
        visited[x][y] = true;

        // Explore 4 directions
        if (dls(maze, x + 1, y, visited, depth + 1) ||  // down
            dls(maze, x - 1, y, visited, depth + 1) ||  // up
            dls(maze, x, y + 1, visited, depth + 1) ||  // right
            dls(maze, x, y - 1, visited, depth + 1)) {  // left
            return true;
        }

        // Backtrack (optional but good practice)
        visited[x][y] = false;

        return false;
    }

    public static void main(String[] args) {

        int[][] maze = {
                {1, 1, 0, 1},
                {0, 1, 1, 0},
                {1, 1, 1, 1},
                {0, 0, 1, 1}
        };

        boolean[][] visited = new boolean[n][m];

        if (dls(maze, 0, 0, visited, 0))
            System.out.println("Path found within depth limit!");
        else
            System.out.println("No path within depth limit.");
    }
}