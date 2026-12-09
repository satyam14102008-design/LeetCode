class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // Build a boolean array for mappings: canReplace[c1][c2] = true if c1 can become c2
        boolean[][] canReplace = new boolean[128][128];
        
        // Character must be equal to itself (no replacement needed)
        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }
        
        // Add direct mappings
        for (char[] m : mappings) {
            canReplace[m[0]][m[1]] = true;
        }
        
        int n = s.length(), m = sub.length();
        
        // Try each starting position
        for (int start = 0; start + m <= n; start++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                char sc = sub.charAt(j);
                char tc = s.charAt(start + j);
                if (!canReplace[sc][tc]) {
                    match = false;
                    break;
                }
            }
            if (match) return true;
        }
        
        return false;
    }
}