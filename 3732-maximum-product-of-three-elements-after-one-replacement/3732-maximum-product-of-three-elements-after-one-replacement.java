class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        // sort
        int[] a = nums.clone();
        Arrays.sort(a);
        
        // caseA: max product of 3
        long caseA = Math.max(
            (long)a[n-1]*a[n-2]*a[n-3],
            (long)a[0]*a[1]*a[n-1]
        );
        
        // caseB: max abs pair product
        long maxAbs = Math.max(
            Math.abs((long)a[n-1]*a[n-2]),
            Math.abs((long)a[0]*a[1])
        );
        maxAbs = Math.max(maxAbs, Math.abs((long)a[0]*a[n-1]));
        
        long caseB = 100000L * maxAbs;
        
        return Math.max(caseA, caseB);
    }
}