class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        List<Integer> counts = new ArrayList<>();
        for (int f : freq) {
            if (f > 0) counts.add(f);
        }

        // Already have at most k distinct characters.
        if (counts.size() <= k) return 0;

        // Delete all occurrences of the least frequent characters first.
        Collections.sort(counts);

        int deletions = 0;
        int toRemove = counts.size() - k;

        for (int i = 0; i < toRemove; i++) {
            deletions += counts.get(i);
        }

        return deletions;
    }
}