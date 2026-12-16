class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        // left[i] = length of longest non-decreasing subarray ending at i
        int[] left = new int[n];
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // right[i] = length of longest non-decreasing subarray starting at i
        int[] right = new int[n];
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            // Best without replacing nums[i]
            ans = Math.max(ans, left[i]);

            int L = (i > 0) ? left[i - 1] : 0;
            int R = (i + 1 < n) ? right[i + 1] : 0;

            // Replace nums[i] and use only the left side
            ans = Math.max(ans, L + 1);

            // Replace nums[i] and use only the right side
            ans = Math.max(ans, R + 1);

            // Replace nums[i] and bridge both sides.
            // We can choose any value x with nums[i-1] <= x <= nums[i+1].
            if (L == 0 || R == 0 || nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, L + 1 + R);
            }
        }

        return ans;
    }
}