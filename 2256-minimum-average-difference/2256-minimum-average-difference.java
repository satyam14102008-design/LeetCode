class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        
        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }
        
        long minDiff = Long.MAX_VALUE;
        int resultIndex = 0;
        long leftSum = 0;
        
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long leftAvg = leftSum / (i + 1);
            
            long rightAvg = 0;
            if (i < n - 1) {
                long rightSum = totalSum - leftSum;
                rightAvg = rightSum / (n - i - 1);
            }
            
            long diff = Math.abs(leftAvg - rightAvg);
            
            if (diff < minDiff) {
                minDiff = diff;
                resultIndex = i;
            }
        }
        
        return resultIndex;
    }
}