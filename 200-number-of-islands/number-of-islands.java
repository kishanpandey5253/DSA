class Solution {
    static void dfs(char[][] grid , int[][] visit , int i , int j ){
        visit[i][j] = 1;

        if(j-1>=0 && grid[i][j-1]=='1' && visit[i][j-1] == 0){
            dfs(grid , visit , i , j-1);
        }
        if(j+1<grid[0].length && grid[i][j+1] == '1' && visit[i][j+1] == 0){
            dfs(grid , visit , i , j+1);
        }
        if(i-1>=0 && grid[i-1][j] == '1' && visit[i-1][j] == 0){
            dfs(grid , visit , i-1 , j);
        }
        if(i+1<grid.length && grid[i+1][j] == '1' && visit[i+1][j]==0){
           dfs(grid , visit , i+1 , j);
        }
    }
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] visit = new int[m][n];
        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1' && visit[i][j] == 0) {
                    count++;
                    dfs(grid, visit, i, j);
                }
            }
        }
        return count;
    }
}