class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Step 1: Assign unique IDs to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }
        
        // Step 2: Build graphs
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];
        
        for (int i = 0; i < m; i++) groupGraph.add(new ArrayList<>());
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());
        
        for (int i = 0; i < n; i++) {
            int currGroup = group[i];
            for (int prev : beforeItems.get(i)) {
                int prevGroup = group[prev];
                if (currGroup == prevGroup) {
                    // Same group: item-level dependency
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;
                } else {
                    // Different groups: group-level dependency
                    groupGraph.get(prevGroup).add(currGroup);
                    groupIndegree[currGroup]++;
                }
            }
        }
        
        // Step 3: Topological sort groups
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);
        if (groupOrder.size() != m) return new int[0]; // cycle in groups
        
        // Step 4: Topological sort items
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree);
        if (itemOrder.size() != n) return new int[0]; // cycle in items
        
        // Step 5: Arrange items by group order
        Map<Integer, List<Integer>> groupToItems = new HashMap<>();
        for (int item : itemOrder) {
            groupToItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }
        
        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> items = groupToItems.get(g);
            if (items != null) {
                for (int item : items) {
                    result[idx++] = item;
                }
            }
        }
        
        return result;
    }
    
    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) queue.offer(i);
        }
        
        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order;
    }
}