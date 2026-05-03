//  Implement Depth First Search to solve Maze problem. 

public class MazeDFS {

    static int n = 4, m = 4;

    static boolean dfs(int[][] maze, int x, int y, boolean[][] visited) {

        // Check boundaries and validity
        if (x < 0 || y < 0 || x >= n || y >= m ||
            maze[x][y] == 0 || visited[x][y]) {
            return false;
        }

        // Destination reached
        if (x == n - 1 && y == m - 1) {
            return true;
        }

        // Mark visited
        visited[x][y] = true;

        // Move in 4 directions
        if (dfs(maze, x + 1, y, visited) ||  // down
            dfs(maze, x - 1, y, visited) ||  // up
            dfs(maze, x, y + 1, visited) ||  // right
            dfs(maze, x, y - 1, visited)) {  // left
            return true;
        }

        return false; // No path found
    }

    public static void main(String[] args) {

        int[][] maze = {
                {1, 1, 0, 1},
                {0, 1, 1, 0},
                {1, 1, 1, 1},
                {0, 0, 1, 1}
        };

        boolean[][] visited = new boolean[n][m];

        if (dfs(maze, 0, 0, visited))
            System.out.println("Path exists!");
        else
            System.out.println("No path found!");
    }
}