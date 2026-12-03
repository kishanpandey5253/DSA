
class Solution {

    public void dfs(int row, int col, int[][] grid, int m, int n) {

        if(row < 0 || row >= m || col < 0 || col >= n || grid[row][col] == 0) {
            return;
        }

        grid[row][col] = 0;

        dfs(row - 1, col, grid, m, n);
        dfs(row + 1, col, grid, m, n);
        dfs(row, col - 1, grid, m, n);
        dfs(row, col + 1, grid, m, n);
    }

    public int numEnclaves(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        for(int i = 0; i < m; i++) {
            dfs(i, 0, grid, m, n);
            dfs(i, n - 1, grid, m, n);
        }

        for(int j = 0; j < n; j++) {
            dfs(0, j, grid, m, n);
            dfs(m - 1, j, grid, m, n);
        }

        int count = 0;

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 1) {
                    count++;
                }
            }
        }

        return count;
    }
}
