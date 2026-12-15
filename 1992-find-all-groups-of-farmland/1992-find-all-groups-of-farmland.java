class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        boolean[][] visited = new boolean[m][n];
        List<int[]> result = new ArrayList<>();
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1 && !visited[i][j]) {
                    // Find bottom-right corner
                    int r2 = i, c2 = j;
                    
                    // Extend right along row i
                    while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                        c2++;
                    }
                    
                    // Extend down along column c2
                    while (r2 + 1 < m && land[r2 + 1][c2] == 1) {
                        r2++;
                    }
                    
                    // Mark all cells in rectangle as visited
                    for (int r = i; r <= r2; r++) {
                        for (int c = j; c <= c2; c++) {
                            visited[r][c] = true;
                        }
                    }
                    
                    result.add(new int[]{i, j, r2, c2});
                }
            }
        }
        
        return result.toArray(new int[result.size()][]);
    }
}