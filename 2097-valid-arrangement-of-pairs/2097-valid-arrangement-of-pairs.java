class Solution {
    public int[][] validArrangement(int[][] pairs) {
        // Build adjacency list and degree maps
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> outDeg = new HashMap<>();
        Map<Integer, Integer> inDeg = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            outDeg.merge(u, 1, Integer::sum);
            inDeg.merge(v, 1, Integer::sum);
        }

        // Find start node: out - in == 1, else any node with outgoing edges
        int start = pairs[0][0];
        for (int node : outDeg.keySet()) {
            int diff = outDeg.getOrDefault(node, 0) - inDeg.getOrDefault(node, 0);
            if (diff == 1) {
                start = node;
                break;
            }
        }

        // Hierholzer's algorithm (iterative)
        Deque<Integer> stack = new ArrayDeque<>();
        LinkedList<Integer> path = new LinkedList<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();
            Deque<Integer> neighbors = graph.get(node);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.poll());
            } else {
                path.addFirst(stack.pop());
            }
        }

        // Build result from consecutive nodes in path
        int n = pairs.length;
        int[][] result = new int[n][2];
        Iterator<Integer> it = path.iterator();
        int prev = it.next();
        int idx = 0;
        while (it.hasNext()) {
            int cur = it.next();
            result[idx][0] = prev;
            result[idx][1] = cur;
            prev = cur;
            idx++;
        }
        return result;
    }
}