class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        // Build graph and calculate indegree/outdegree
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            adj.putIfAbsent(u, new ArrayDeque<>());
            adj.putIfAbsent(v, new ArrayDeque<>());

            adj.get(u).add(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : adj.keySet()) {
            int outDegree = out.getOrDefault(node, 0);
            int inDegree = in.getOrDefault(node, 0);

            if (outDegree - inDegree == 1) {
                start = node;
                break;
            }
        }

        // Hierholzer's Algorithm (Iterative DFS)
        Stack<Integer> stack = new Stack<>();
        List<Integer> path = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();

            if (adj.get(node) != null && !adj.get(node).isEmpty()) {
                int next = adj.get(node).poll();
                stack.push(next);
            } else {
                path.add(stack.pop());
            }
        }

        // Reverse the path
        Collections.reverse(path);

        // Convert path into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}