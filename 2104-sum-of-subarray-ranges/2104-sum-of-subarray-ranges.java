class Solution {
    public long subArrayRanges(int[] nums) {
        return sumOfSubarrayMaximums(nums) - sumOfSubarrayMinimums(nums);
    }

    private long sumOfSubarrayMinimums(int[] nums) {
        int n = nums.length;
        int[] prevLess = new int[n];
        int[] nextLessOrEqual = new int[n];

        Deque<Integer> stack = new ArrayDeque<>();

        // Previous strictly smaller element
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            prevLess[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear();

        // Next smaller or equal element
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) {
                stack.pop();
            }
            nextLessOrEqual[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            long leftChoices = i - prevLess[i];
            long rightChoices = nextLessOrEqual[i] - i;
            sum += (long) nums[i] * leftChoices * rightChoices;
        }

        return sum;
    }

    private long sumOfSubarrayMaximums(int[] nums) {
        int n = nums.length;
        int[] prevGreater = new int[n];
        int[] nextGreaterOrEqual = new int[n];

        Deque<Integer> stack = new ArrayDeque<>();

        // Previous strictly greater element
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[i]) {
                stack.pop();
            }
            prevGreater[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear();

        // Next greater or equal element
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                stack.pop();
            }
            nextGreaterOrEqual[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            long leftChoices = i - prevGreater[i];
            long rightChoices = nextGreaterOrEqual[i] - i;
            sum += (long) nums[i] * leftChoices * rightChoices;
        }

        return sum;
    }
}