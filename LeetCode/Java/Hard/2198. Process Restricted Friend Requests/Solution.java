
class Solution {

    int[] parent;
    int[] size;

    int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    void union(int a, int b) {

        int pa = find(a);
        int pb = find(b);

        if (pa == pb) return;

        if (size[pa] < size[pb]) {
            int temp = pa;
            pa = pb;
            pb = temp;
        }

        parent[pb] = pa;
        size[pa] += size[pb];
    }

    public boolean[] friendRequests(
        int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in same component
            if (pu == pv) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            // Check every restriction
            for (int[] r : restrictions) {

                int a = find(r[0]);
                int b = find(r[1]);

                if ((a == pu && b == pv) ||
                    (a == pv && b == pu)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {

                union(pu, pv);
                ans[i] = true;

            } else {

                ans[i] = false;
            }
        }

        return ans;
    }
}
