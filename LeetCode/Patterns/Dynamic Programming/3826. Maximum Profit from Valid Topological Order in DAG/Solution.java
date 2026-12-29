import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int maxMask = 1 << n;
        
        // need[i] stores the bitmask of all prerequisites (u) that must come before node i
        int[] need = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            need[v] |= (1 << u);
        }

        // dp[mask] = max profit achievable after placing the subset of nodes in `mask`
        int[] dp = new int[maxMask];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < maxMask; mask++) {
            // Skip unreachable states
            if (dp[mask] == -1) continue;

            // Next node placed gets the 1-based position: (number of placed nodes) + 1
            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                // Skip if node i is already in the current mask
                if ((mask & (1 << i)) != 0) continue;

                // Check if all prerequisites of node i have already been placed
                if ((mask & need[i]) == need[i]) {
                    int nextMask = mask | (1 << i);
                    dp[nextMask] = Math.max(dp[nextMask], dp[mask] + score[i] * pos);
                }
            }
        }

        return dp[maxMask - 1];
    }
}
