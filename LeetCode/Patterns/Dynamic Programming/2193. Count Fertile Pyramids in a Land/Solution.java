class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid, true) + count(grid, false);
    }
    private int count(int[][] grid, boolean isRegular){
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int total = 0;
        int startRow = isRegular ? m - 1 : 0;
        int endRow = isRegular ? -1 : m;
        int step = isRegular ? -1 : 1;
        for(int i = startRow ; i != endRow ; i += step){
            for(int j = 0 ; j < n ; j++){
                if(grid[i][j] == 0){
                    dp[i][j] = 0;
                    continue;
                }
                int nextRow = i + (isRegular ? 1 : -1);
                if(nextRow < 0 || nextRow >= m || j == 0 || j == n - 1){
                    dp[i][j] = 1;
                }
                else{
                    int minSupport = Math.min(dp[nextRow][j - 1], Math.min(dp[nextRow][j], dp[nextRow][j + 1]));
                    dp[i][j] = 1 + minSupport;
                }
                if(dp[i][j] > 1){
                    total += dp[i][j] - 1;
                }
            }
        }
        return total;
    }
}