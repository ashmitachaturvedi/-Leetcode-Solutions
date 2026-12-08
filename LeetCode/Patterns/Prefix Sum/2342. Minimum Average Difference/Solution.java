class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int minIndex = 0;
        long minDiff = Long.MAX_VALUE;
        
        // Calculate total sum first using long to prevent integer overflow
        long suffixSum = 0;
        for (int num : nums) {
            suffixSum += num;
        }
        
        long prefixSum = 0;
        
        for (int i = 0; i < n; i++) {
            // Update running sums for left and right subarrays
            prefixSum += nums[i];
            suffixSum -= nums[i];
            
            // Calculate floor-rounded averages
            long leftAvg = prefixSum / (i + 1);
            // Avoid division by zero at the last index
            long rightAvg = (i == n - 1) ? 0 : suffixSum / (n - i - 1);
            
            long currentDiff = Math.abs(leftAvg - rightAvg);
            
            // Strictly less than (<) ensures we keep the smallest index on ties
            if (currentDiff < minDiff) {
                minDiff = currentDiff;
                minIndex = i;
            }
        }
        
        return minIndex;
    }
}
