/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;

        while (left < right) {
            // Avoid integer overflow
            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {
                right = mid;       // mid could be the first bad version
            } else {
                left = mid + 1;    // first bad version must be after mid
            }
        }

        return left;
    }
}