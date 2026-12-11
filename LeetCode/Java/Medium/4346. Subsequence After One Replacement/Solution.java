class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length() , m = t.length();
        if(n > m) return false;

        int a = 0;
        int b = 0;
        for(int j = 0 ; j < m ; j++){
            char ch = t.charAt(j);
            int nextB = (b < n && ch == s.charAt(b)) ? b + 1 : b;
            b = Math.max(a + 1 , nextB);
            if(a < n && ch == s.charAt(a)){
                a++;
            }
        }
        return b >= n;
    }
}
