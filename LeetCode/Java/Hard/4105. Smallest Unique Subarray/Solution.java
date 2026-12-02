
class Solution {

    private void countSort(int[] input, int[] output,
                           int[] rank, int k,
                           boolean second, int classes) {

        int[] count = new int[classes + 1];

        for (int idx : input) {
            int key;

            if (second) {
                key = (idx + k < rank.length)
                    ? rank[idx + k] + 1 : 0;
            } else {
                key = rank[idx] + 1;
            }

            count[key]++;
        }

        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }

        for (int i = input.length - 1; i >= 0; i--) {
            int idx = input[i];

            int key;
            if (second) {
                key = (idx + k < rank.length)
                    ? rank[idx + k] + 1 : 0;
            } else {
                key = rank[idx] + 1;
            }

            output[--count[key]] = idx;
        }
    }

    private int[] buildSuffixArray(int[] nums) {

        int n = nums.length;

        int[] sa = new int[n];
        int[] temp = new int[n];
        int[] rank = nums.clone();
        int[] newRank = new int[n];

        int classes = 0;

        // Coordinate compression
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                classes++;
            }
        }

        for (int i = 0; i < n; i++) {
            rank[i] = Arrays.binarySearch(
                sorted, nums[i]
            );
            sa[i] = i;
        }

        classes = 0;
        for (int i = 0; i < n; i++) {
            classes = Math.max(classes, rank[i] + 1);
        }

        // Build suffix array using doubling
        for (int k = 1; k < n; k *= 2) {

            countSort(sa, temp, rank, k, true, classes);
            countSort(temp, sa, rank, k, false, classes);

            int newClasses = 1;
            newRank[sa[0]] = 0;

            for (int i = 1; i < n; i++) {

                int a = sa[i - 1];
                int b = sa[i];

                int aSecond = (a + k < n)
                    ? rank[a + k] : -1;

                int bSecond = (b + k < n)
                    ? rank[b + k] : -1;

                if (rank[a] != rank[b] ||
                    aSecond != bSecond) {
                    newClasses++;
                }

                newRank[b] = newClasses - 1;
            }

            int[] swap = rank;
            rank = newRank;
            newRank = swap;

            classes = newClasses;

            if (classes == n) break;
        }

        return sa;
    }

    public int smallestUniqueSubarray(int[] nums) {

        int n = nums.length;

        int[] sa = buildSuffixArray(nums);

        // Find the rank of each suffix
        int[] pos = new int[n];

        for (int i = 0; i < n; i++) {
            pos[sa[i]] = i;
        }

        // Kasai's algorithm: calculate LCP
        int[] lcp = new int[n];
        int h = 0;

        for (int i = 0; i < n; i++) {

            int r = pos[i];

            if (r == 0) {
                h = 0;
                continue;
            }

            int j = sa[r - 1];

            while (i + h < n && j + h < n &&
                   nums[i + h] == nums[j + h]) {
                h++;
            }

            lcp[r] = h;

            if (h > 0) h--;
        }

        // Find minimum unique subarray length
        int ans = n;

        for (int i = 0; i < n; i++) {

            int r = pos[i];

            int leftLCP = lcp[r];

            int rightLCP = (r + 1 < n)
                ? lcp[r + 1] : 0;

            int requiredLength =
                Math.max(leftLCP, rightLCP) + 1;

            if (requiredLength <= n - i) {
                ans = Math.min(ans, requiredLength);
            }
        }

        return ans;
    }
}
