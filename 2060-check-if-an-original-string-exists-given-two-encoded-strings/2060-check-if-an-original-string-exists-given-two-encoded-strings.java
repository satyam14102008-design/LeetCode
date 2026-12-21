class Solution {
    private String s1, s2;
    private int n, m;
    private Map<Long, Boolean> memo = new HashMap<>();

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        return dfs(0, 0, 0);
    }

    /**
     * diff > 0: s1 has `diff` extra unmatched wildcard characters
     * diff < 0: s2 has `-diff` extra unmatched wildcard characters
     * diff == 0: both sides are aligned
     */
    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        long key = ((long) i << 40) | ((long) j << 32) | (diff + 100000L);
        Boolean cached = memo.get(key);
        if (cached != null) return cached;

        boolean result = false;

        if (diff == 0) {
            // Both next characters are letters: they must match.
            if (i < n && j < m && isLetter(s1.charAt(i)) && isLetter(s2.charAt(j))) {
                if (s1.charAt(i) == s2.charAt(j)) {
                    result = dfs(i + 1, j + 1, 0);
                }
            }

            // Parse a number from s1.
            if (!result && i < n && isDigit(s1.charAt(i))) {
                int value = 0;
                for (int k = i; k < n && k < i + 3 && isDigit(s1.charAt(k)); k++) {
                    value = value * 10 + (s1.charAt(k) - '0');
                    if (dfs(k + 1, j, diff + value)) {
                        result = true;
                        break;
                    }
                }
            }

            // Parse a number from s2.
            if (!result && j < m && isDigit(s2.charAt(j))) {
                int value = 0;
                for (int k = j; k < m && k < j + 3 && isDigit(s2.charAt(k)); k++) {
                    value = value * 10 + (s2.charAt(k) - '0');
                    if (dfs(i, k + 1, diff - value)) {
                        result = true;
                        break;
                    }
                }
            }
        } else if (diff > 0) {
            // s1 has extra wildcard characters; consume them from s2.
            if (j < m) {
                char c = s2.charAt(j);

                if (isLetter(c)) {
                    result = dfs(i, j + 1, diff - 1);
                } else {
                    int value = 0;
                    for (int k = j; k < m && k < j + 3 && isDigit(s2.charAt(k)); k++) {
                        value = value * 10 + (s2.charAt(k) - '0');
                        if (dfs(i, k + 1, diff - value)) {
                            result = true;
                            break;
                        }
                    }
                }
            }
        } else {
            // s2 has extra wildcard characters; consume them from s1.
            if (i < n) {
                char c = s1.charAt(i);

                if (isLetter(c)) {
                    result = dfs(i + 1, j, diff + 1);
                } else {
                    int value = 0;
                    for (int k = i; k < n && k < i + 3 && isDigit(s1.charAt(k)); k++) {
                        value = value * 10 + (s1.charAt(k) - '0');
                        if (dfs(k + 1, j, diff + value)) {
                            result = true;
                            break;
                        }
                    }
                }
            }
        }

        memo.put(key, result);
        return result;
    }

    private boolean isDigit(char c) {
        return c >= '1' && c <= '9';
    }

    private boolean isLetter(char c) {
        return c >= 'a' && c <= 'z';
    }
}