class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        char[] arr = hamsters.toCharArray();
        int count = 0;
        
        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // Check if already fed by a bucket on the left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                // Try to place bucket on the right
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                }
                // Try to place bucket on the left
                else if (i - 1 >= 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                }
                // Cannot feed this hamster
                else {
                    return -1;
                }
            }
        }
        
        return count;
    }
}