import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign unique group IDs to items that belong to no group (-1)
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        // 2. Initialize adjacency lists and in-degree arrays for both items and groups
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[groupId];
        for (int i = 0; i < groupId; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // 3. Populate both graphs based on beforeItems
        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                // Item-level dependency
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                // Group-level dependency (only if they are in different groups)
                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        // 4. Perform Topological Sort on both graphs
        List<Integer> itemOrder = topologicalSort(itemGraph, itemIndegree);
        List<Integer> groupOrder = topologicalSort(groupGraph, groupIndegree);

        // If a cycle exists in either graph, no valid ordering is possible
        if (itemOrder.isEmpty() || groupOrder.isEmpty()) {
            return new int[0];
        }

        // 5. Group the sorted items by their group ID while preserving item order
        Map<Integer, List<Integer>> orderedGroups = new HashMap<>();
        for (int item : itemOrder) {
            orderedGroups.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // 6. Flatten the grouped items following the sorted group order
        int[] result = new int[n];
        int index = 0;
        for (int gId : groupOrder) {
            List<Integer> items = orderedGroups.getOrDefault(gId, Collections.emptyList());
            for (int item : items) {
                result[index++] = item;
            }
        }

        return result;
    }

    private List<Integer> topologicalSort(List<List<Integer>> graph, int[] indegree) {
        List<Integer> sorted = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            sorted.add(curr);

            for (int next : graph.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        // Return empty list if a cycle prevented visiting all nodes
        return sorted.size() == graph.size() ? sorted : Collections.emptyList();
    }
}
