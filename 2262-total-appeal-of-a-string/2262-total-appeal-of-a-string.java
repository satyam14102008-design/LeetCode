import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long totalAppeal = 0;
        long appealEndingHere = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';

            // Substrings starting after last[c] gain s[i] as a new distinct char.
            appealEndingHere += i - last[c];

            totalAppeal += appealEndingHere;
            last[c] = i;
        }

        return totalAppeal;
    }
}