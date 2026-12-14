class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] dp = new int[m][n];
        int result = 0;
        
        // Count pyramids (apex on top, expanding downward)
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    if (i == m - 1 || j == 0 || j == n - 1) {
                        dp[i][j] = 1;
                    } else {
                        dp[i][j] = 1 + Math.min(dp[i + 1][j - 1],
                                       Math.min(dp[i + 1][j], dp[i + 1][j + 1]));
                    }
                    result += dp[i][j] - 1;
                }
            }
        }
        
        // Reset dp and count inverse pyramids (apex on bottom, expanding upward)
        dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    if (i == 0 || j == 0 || j == n - 1) {
                        dp[i][j] = 1;
                    } else {
                        dp[i][j] = 1 + Math.min(dp[i - 1][j - 1],
                                       Math.min(dp[i - 1][j], dp[i - 1][j + 1]));
                    }
                    result += dp[i][j] - 1;
                }
            }
        }
        
        return result;
    }
}