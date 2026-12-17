class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        int ans = 2;

        for (int i = 2; i < n; i++) {
            long d1 = (long) nums[i] - nums[i - 1];
            long d2 = (long) nums[i - 1] - nums[i - 2];
            left[i] = (d1 == d2) ? left[i - 1] + 1 : 2;
            ans = Math.max(ans, left[i]);
        }

        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            long d1 = (long) nums[i + 1] - nums[i];
            long d2 = (long) nums[i + 2] - nums[i + 1];
            right[i] = (d1 == d2) ? right[i + 1] + 1 : 2;
        }

        // Replace the first or last element
        ans = Math.max(ans, right[1] + 1);
        ans = Math.max(ans, left[n - 2] + 1);

        // Replace a middle element nums[i]
        for (int i = 1; i < n - 1; i++) {
            int l = i - 1;
            int r = i + 1;

            ans = Math.max(ans, left[l] + 1);
            ans = Math.max(ans, right[r] + 1);

            long span = (long) nums[r] - nums[l];
            if (span % 2 != 0) {
                continue;
            }

            long diff = span / 2;
            int len = 3;

            if (l > 0 && (long) nums[l] - nums[l - 1] == diff) {
                len += left[l] - 1;
            }
            if (r < n - 1 && (long) nums[r + 1] - nums[r] == diff) {
                len += right[r] - 1;
            }

            ans = Math.max(ans, len);
        }

        return ans;
    }
}
