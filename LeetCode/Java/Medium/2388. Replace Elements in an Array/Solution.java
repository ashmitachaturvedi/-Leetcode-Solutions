class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> indexMap = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            indexMap.put(nums[i], i);
        }
        
        for (int[] op : operations) {
            int idx = indexMap.get(op[0]);
            nums[idx] = op[1];
            
            indexMap.remove(op[0]);
            indexMap.put(op[1], idx);
        }
        
        return nums;
    }
}
