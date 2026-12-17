class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] diff = new int[n - 1];
        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        // endLen[i]: longest arithmetic subarray ending at i
        int[] endLen = new int[n];
        endLen[0] = 1;
        endLen[1] = 2;
        for (int i = 2; i < n; i++) {
            if (diff[i - 1] == diff[i - 2]) {
                endLen[i] = endLen[i - 1] + 1;
            } else {
                endLen[i] = 2;
            }
        }

        // startLen[i]: longest arithmetic subarray starting at i
        int[] startLen = new int[n];
        startLen[n - 1] = 1;
        startLen[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                startLen[i] = startLen[i + 1] + 1;
            } else {
                startLen[i] = 2;
            }
        }

        int ans = 1;

        // No replacement.
        for (int len : endLen) {
            ans = Math.max(ans, len);
        }

        // Replace an endpoint of the chosen subarray.
        for (int k = 0; k < n - 1; k++) {
            ans = Math.max(ans, 1 + startLen[k + 1]);
        }
        for (int k = 1; k < n; k++) {
            ans = Math.max(ans, 1 + endLen[k - 1]);
        }

        // Replace an interior element k.
        for (int k = 1; k <= n - 2; k++) {
            int leftLen = endLen[k - 1];
            int rightLen = startLen[k + 1];
            long gap = (long) nums[k + 1] - nums[k - 1];

            // Use full left and full right arithmetic segments.
            if (leftLen >= 2 && rightLen >= 2) {
                int dLeft = nums[k - 1] - nums[k - 2];
                int dRight = nums[k + 2] - nums[k + 1];

                if (dLeft == dRight && gap == 2L * dLeft) {
                    ans = Math.max(ans, leftLen + 1 + rightLen);
                }
            }

            // Use only nums[k - 1] on the left, and full right segment.
            if (rightLen >= 2) {
                int dRight = nums[k + 2] - nums[k + 1];
                if (gap == 2L * dRight) {
                    ans = Math.max(ans, 1 + 1 + rightLen);
                }
            }

            // Use full left segment, and only nums[k + 1] on the right.
            if (leftLen >= 2) {
                int dLeft = nums[k - 1] - nums[k - 2];
                if (gap == 2L * dLeft) {
                    ans = Math.max(ans, leftLen + 1 + 1);
                }
            }

            // Both sides have length 1.
            if (leftLen == 1 && rightLen == 1 && gap % 2 == 0) {
                ans = Math.max(ans, 3);
            }
        }

        return ans;
    }
}