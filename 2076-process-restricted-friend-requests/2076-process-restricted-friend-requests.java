class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int ru = find(parent, u);
            int rv = find(parent, v);

            // Already in same component -> success
            if (ru == rv) {
                result[i] = true;
                continue;
            }

            // Check if merging would violate any restriction
            boolean canMerge = true;
            for (int[] r : restrictions) {
                int rx = find(parent, r[0]);
                int ry = find(parent, r[1]);
                if ((rx == ru && ry == rv) || (rx == rv && ry == ru)) {
                    canMerge = false;
                    break;
                }
            }

            if (canMerge) {
                union(parent, rank, ru, rv);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path compression
            x = parent[x];
        }
        return x;
    }

    private void union(int[] parent, int[] rank, int ra, int rb) {
        if (rank[ra] < rank[rb]) {
            int temp = ra;
            ra = rb;
            rb = temp;
        }
        parent[rb] = ra;
        if (rank[ra] == rank[rb]) {
            rank[ra]++;
        }
    }
}