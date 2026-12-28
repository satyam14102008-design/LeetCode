class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark coverage from all existing working bulbs.
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int additionalBulbs = 0;
        int activeCoverage = 0;
        int coveredByAddedUntil = -1;

        for (int i = 0; i < n; i++) {
            activeCoverage += diff[i];

            boolean coveredByExisting = activeCoverage > 0;
            boolean coveredByAdded = i <= coveredByAddedUntil;

            if (coveredByExisting || coveredByAdded) {
                continue;
            }

            // Position i is the leftmost uncovered position.
            // Place a new bulb as far right as possible: at i + 1.
            additionalBulbs++;
            coveredByAddedUntil = Math.min(n - 1, i + 2);
        }

        return additionalBulbs;
    }
}