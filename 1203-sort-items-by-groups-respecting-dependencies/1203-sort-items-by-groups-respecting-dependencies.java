class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign unique group IDs to ungrouped items (-1) so they stay contiguous on their own
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // 2. Build item dependency graph and group dependency graph
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<Set<Integer>> groupGraph = new ArrayList<>(m);
        int[] groupInDegree = new int[m];
        for (int g = 0; g < m; g++) {
            groupGraph.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                int prevGroup = group[prev];
                if (prevGroup != currGroup && groupGraph.get(prevGroup).add(currGroup)) {
                    groupInDegree[currGroup]++;
                }
            }
        }

        // 3. Topologically sort groups and items using a single shared helper
        List<Integer> groupOrder = topoSort(groupGraph, groupInDegree, m);
        List<Integer> itemOrder = topoSort(itemGraph, itemInDegree, n);

        if (groupOrder.isEmpty() || itemOrder.isEmpty()) {
            return new int[0];
        }

        // 4. Bucket sorted items by their group ID
        Map<Integer, List<Integer>> groupedItems = new HashMap<>(m);
        for (int g = 0; g < m; g++) {
            groupedItems.put(g, new ArrayList<>());
        }
        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        // 5. Stitch items together in topological group order
        int[] ans = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                ans[idx++] = item;
            }
        }
        return ans;
    }

    private List<Integer> topoSort(List<? extends Iterable<Integer>> graph, int[] inDegree, int totalNodes) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(totalNodes);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == totalNodes ? order : Collections.emptyList();
    }
}