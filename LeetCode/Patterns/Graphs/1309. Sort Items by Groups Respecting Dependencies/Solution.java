
class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Graphs
        List<Integer>[] groupGraph = new ArrayList[m];
        List<Integer>[] itemGraph = new ArrayList[n];

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Step 2: Build both graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // Item dependency: prev -> i
                itemGraph[prev].add(i);

                // Count only internal group dependencies here
                if (group[prev] == group[i]) {
                    itemIndegree[i]++;
                } else {
                    // Group dependency
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 3: Topologically sort groups
        List<Integer> sortedGroups =
            topoSort(m, groupGraph, groupIndegree);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Step 4: Collect items belonging to each group
        List<Integer>[] groupItems = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groupItems[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            groupItems[group[i]].add(i);
        }

        // Step 5: Sort items inside each group
        List<Integer> answer = new ArrayList<>();

        for (int g : sortedGroups) {

            List<Integer> sortedItems =
                new ArrayList<>();

            Queue<Integer> q = new LinkedList<>();

            for (int item : groupItems[g]) {
                if (itemIndegree[item] == 0) {
                    q.offer(item);
                }
            }

            while (!q.isEmpty()) {

                int curr = q.poll();
                sortedItems.add(curr);

                for (int next : itemGraph[curr]) {

                    if (group[next] == g) {
                        itemIndegree[next]--;

                        if (itemIndegree[next] == 0) {
                            q.offer(next);
                        }
                    }
                }
            }

            // Cycle detected inside this group
            if (sortedItems.size() != groupItems[g].size()) {
                return new int[0];
            }

            answer.addAll(sortedItems);
        }

        // Step 6: Convert to array
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = answer.get(i);
        }

        return result;
    }

    // Kahn's algorithm for group graph
    private List<Integer> topoSort(
        int n, List<Integer>[] graph, int[] indegree) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        while (!q.isEmpty()) {

            int curr = q.poll();
            result.add(curr);

            for (int next : graph[curr]) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return result;
    }
}
