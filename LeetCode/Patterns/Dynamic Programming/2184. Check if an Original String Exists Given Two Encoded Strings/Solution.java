class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        // diff ranges from -999 to +999 (max 3 consecutive digits = 999), offset by 1000
        Boolean[][][] memo = new Boolean[n + 1][m + 1][2000];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // 1. s1 is behind or tied (diff <= 0) and s1[i] is a digit: expand consecutive digits in s1
        if (diff <= 0 && i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // 2. s2 is behind or tied (diff >= 0) and s2[j] is a digit: expand consecutive digits in s2
        if (diff >= 0 && j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num, memo)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // 3. s1 has an unconsumed wildcard lead (diff > 0) and s2[j] is a letter
        if (diff > 0) {
            boolean res = j < m && dfs(s1, s2, i, j + 1, diff - 1, memo);
            return memo[i][j][diff + 1000] = res;
        }

        // 4. s2 has an unconsumed wildcard lead (diff < 0) and s1[i] is a letter
        if (diff < 0) {
            boolean res = i < n && dfs(s1, s2, i + 1, j, diff + 1, memo);
            return memo[i][j][diff + 1000] = res;
        }

        // 5. Neither string has a lead (diff == 0) and both point to letters
        boolean res = i < n && j < m && s1.charAt(i) == s2.charAt(j)
                && dfs(s1, s2, i + 1, j + 1, 0, memo);
        return memo[i][j][diff + 1000] = res;
    }
}
