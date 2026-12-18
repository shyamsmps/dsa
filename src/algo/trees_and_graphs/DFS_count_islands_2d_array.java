package algo.trees_and_graphs;

import java.util.HashSet;
import java.util.Set;

/*
 counting distinct groups or regions in a grid or graph.
 Think of it as "flood filling" each region and counting how many times you had to start a new fill.

 Take this grid where 1 represents land and 0 represents water.
 The goal is to count distinct islands (groups of connected 1s):
 */
public class DFS_count_islands_2d_array {


    public int countIslands(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        Set<String> visited = new HashSet<>();
        int count = 0;
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1 && !visited.contains(r + "," + c)) {
                    dfs(grid, r, c, visited, directions);
                    count++;
                }
            }
        }
        return count;
    }
    void dfs(int[][] grid, int r, int c, Set<String> visited, int[][] dirs) {
        String key = r + "," + c;
        if (visited.contains(key)) return;
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length) return;
        if (grid[r][c] != 1) return;
        visited.add(key);
        for (int[] d : dirs) dfs(grid, r + d[0], c + d[1], visited, dirs);
    }

}
