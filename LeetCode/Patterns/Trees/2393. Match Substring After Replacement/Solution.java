class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // ASCII lookup table: allowed[oldChar][newChar] = true
        boolean[][] allowed = new boolean[128][128];
        for (char[] map : mappings) {
            allowed[map[0]][map[1]] = true;
        }
        
        int sLen = s.length();
        int subLen = sub.length();
        
        // Slide sub across every valid starting index in s
        for (int i = 0; i <= sLen - subLen; i++) {
            if (canMatch(s, i, sub, allowed)) {
                return true;
            }
        }
        
        return false;
    }
    
    private boolean canMatch(String s, int start, String sub, boolean[][] allowed) {
        for (int j = 0; j < sub.length(); j++) {
            char subChar = sub.charAt(j);
            char sChar = s.charAt(start + j);
            
            // Valid if characters already match OR a direct mapping exists
            if (subChar != sChar && !allowed[subChar][sChar]) {
                return false;
            }
        }
        return true;
    }
}
