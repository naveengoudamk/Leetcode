class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        int total = count(grid, m, n);
        
        int[][] reversedGrid = new int[m][n];
        for (int i = 0; i < m; i++) {
            reversedGrid[i] = grid[m - 1 - i];
        }
        total += count(reversedGrid, m, n);
        
        return total;
    }
    
    private int count(int[][] grid, int m, int n) {
        int[][] dp = new int[m][n];
        int pyramids = 0;
        
        for (int c = 0; c < n; c++) {
            dp[m - 1][c] = grid[m - 1][c];
        }
        
        for (int r = m - 2; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (c > 0 && c < n - 1 && grid[r + 1][c] == 1) {
                        dp[r][c] = 1 + Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1]);
                    } else {
                        dp[r][c] = 1;
                    }
                    
                    pyramids += dp[r][c] - 1;
                }
            }
        }
        
        return pyramids;
    }
}
