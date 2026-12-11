class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        
        // Check if s is already a subsequence of t (no replacement)
        if (isSubsequence(s, t)) return true;
        
        // pre[i] = position in t after matching s[0..i-1] greedily
        // pre[0] = 0
        int[] pre = new int[n + 1];
        pre[0] = 0;
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            if (j == m) {
                // can't match s[i], so pre[i+1..] invalid
                for (int k = i + 1; k <= n; k++) pre[k] = m + 1; // INF
                break;
            }
            j++;
            pre[i + 1] = j;
        }
        
        // pos[i] = position in t where s[i] is matched in rightmost greedy matching of s[i..n-1]
        // -1 if impossible
        int[] pos = new int[n];
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            if (j < 0) {
                for (int k = i; k >= 0; k--) pos[k] = -1;
                break;
            }
            pos[i] = j;
            j--;
        }
        
        // Try replacing each index i in s
        for (int i = 0; i < n; i++) {
            int p = pre[i]; // prefix uses t[0..p-1], need p <= m
            if (p > m) continue; // prefix invalid
            // replaced s[i] matches t[p], need p < m
            if (p >= m) continue;
            // suffix s[i+1..] must match in t[p+1..]
            if (i == n - 1) return true; // no suffix needed
            if (pos[i + 1] != -1 && pos[i + 1] >= p + 1) return true;
        }
        
        return false;
    }
    
    private boolean isSubsequence(String s, String t) {
        int j = 0;
        for (int i = 0; i < s.length(); i++) {
            while (j < t.length() && t.charAt(j) != s.charAt(i)) j++;
            if (j == t.length()) return false;
            j++;
        }
        return true;
    }
}