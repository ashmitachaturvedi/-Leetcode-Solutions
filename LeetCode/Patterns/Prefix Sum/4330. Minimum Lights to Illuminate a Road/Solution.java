class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                if (right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }
        int currentCoverage = 0;
        int unlitRun = 0;
        int additionalBulbs = 0;

        for (int i = 0; i < n; i++) {
            currentCoverage += diff[i];
            if (currentCoverage == 0) {
                unlitRun++;
            } else {
                additionalBulbs += (unlitRun + 2) / 3;
                unlitRun = 0;
            }
        }

        additionalBulbs += (unlitRun + 2) / 3;

        return additionalBulbs;
    }
}
