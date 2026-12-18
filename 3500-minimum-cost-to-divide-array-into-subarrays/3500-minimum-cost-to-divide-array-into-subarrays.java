import java.util.*;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n];
        long[] prefCost = new long[n];

        long sn = 0, sc = 0;
        for (int i = 0; i < n; i++) {
            sn += nums[i];
            sc += cost[i];
            prefNum[i] = sn;
            prefCost[i] = sc;
        }

        long totalCost = prefCost[n - 1];

        // Coordinate compression for Li Chao tree query points.
        long[] xs = prefNum.clone();
        Arrays.sort(xs);
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || xs[i] != xs[i - 1]) {
                xs[m++] = xs[i];
            }
        }
        xs = Arrays.copyOf(xs, m);

        LiChaoTree cht = new LiChaoTree(xs);

        // Virtual state j = -1: dp[-1] = 0, prefCost[-1] = 0.
        // Line: y = -prefCost[j] * x + dp[j] = 0.
        cht.addLine(0, 0);

        long[] dp = new long[n];

        for (int i = 0; i < n; i++) {
            long best = cht.query(prefNum[i]);

            // If i is an internal boundary, it adds k * (totalCost - prefCost[i]).
            long boundaryPenalty = (i == n - 1)
                    ? 0
                    : (long) k * (totalCost - prefCost[i]);

            dp[i] = prefNum[i] * prefCost[i] + boundaryPenalty + best;

            if (i < n - 1) {
                // For future transitions:
                // dp[j] - prefNum[i] * prefCost[j]
                cht.addLine(-prefCost[i], dp[i]);
            }
        }

        return dp[n - 1] + (long) k * totalCost;
    }

    private static class LiChaoTree {
        private final long[] xs;
        private final Line[] tree;
        private final boolean[] hasLine;

        LiChaoTree(long[] xs) {
            this.xs = xs;
            int size = xs.length * 4 + 5;
            this.tree = new Line[size];
            this.hasLine = new boolean[size];
        }

        void addLine(long m, long b) {
            addLine(new Line(m, b), 1, 0, xs.length - 1);
        }

        private void addLine(Line line, int node, int l, int r) {
            if (!hasLine[node]) {
                tree[node] = line;
                hasLine[node] = true;
                return;
            }

            int mid = (l + r) >>> 1;
            long xl = xs[l];
            long xm = xs[mid];
            long xr = xs[r];

            if (eval(line, xm) < eval(tree[node], xm)) {
                Line tmp = tree[node];
                tree[node] = line;
                line = tmp;
            }

            if (l == r) return;

            if (eval(line, xl) < eval(tree[node], xl)) {
                addLine(line, node << 1, l, mid);
            } else if (eval(line, xr) < eval(tree[node], xr)) {
                addLine(line, node << 1 | 1, mid + 1, r);
            }
        }

        long query(long x) {
            int idx = Arrays.binarySearch(xs, x);
            return query(idx, 1, 0, xs.length - 1, x);
        }

        private long query(int idx, int node, int l, int r, long x) {
            long result = hasLine[node] ? eval(tree[node], x) : Long.MAX_VALUE;

            if (l == r) return result;

            int mid = (l + r) >>> 1;
            if (idx <= mid) {
                result = Math.min(result, query(idx, node << 1, l, mid, x));
            } else {
                result = Math.min(result, query(idx, node << 1 | 1, mid + 1, r, x));
            }
            return result;
        }

        private long eval(Line line, long x) {
            return line.m * x + line.b;
        }

        private static class Line {
            long m, b;

            Line(long m, long b) {
                this.m = m;
                this.b = b;
            }
        }
    }
}