import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign unique group IDs to ungrouped (-1) items
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }
        int totalGroups = nextGroupId;

        // 2. Build item graph and group graph
        List<List<Integer>> itemGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        int[] itemIndegree = new int[n];

        List<Set<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < totalGroups; i++) {
            groupGraph.add(new HashSet<>());
        }
        int[] groupIndegree = new int[totalGroups];

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                int gPrev = group[prev];
                int gCurr = group[curr];
                // Use a Set to avoid duplicate group edges
                if (gPrev != gCurr && groupGraph.get(gPrev).add(gCurr)) {
                    groupIndegree[gCurr]++;
                }
            }
        }

        // 3. Topological sort on groups and items
        List<Integer> sortedGroups = topoSort(totalGroups, groupGraph, groupIndegree);
        if (sortedGroups.isEmpty()) {
            return new int[0];
        }

        List<Integer> sortedItems = topoSort(n, itemGraph, itemIndegree);
        if (sortedItems.isEmpty()) {
            return new int[0];
        }

        // 4. Bucket sorted items by their group
        List<List<Integer>> itemsByGroup = new ArrayList<>();
        for (int i = 0; i < totalGroups; i++) {
            itemsByGroup.add(new ArrayList<>());
        }
        for (int item : sortedItems) {
            itemsByGroup.get(group[item]).add(item);
        }

        // 5. Combine items following the sorted group order
        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            for (int item : itemsByGroup.get(g)) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private <T extends Collection<Integer>> List<Integer> topoSort(
            int numNodes, List<T> graph, int[] indegree) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numNodes; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int nei : graph.get(node)) {
                if (--indegree[nei] == 0) {
                    queue.offer(nei);
                }
            }
        }

        return order.size() == numNodes ? order : new ArrayList<>();
    }
}
