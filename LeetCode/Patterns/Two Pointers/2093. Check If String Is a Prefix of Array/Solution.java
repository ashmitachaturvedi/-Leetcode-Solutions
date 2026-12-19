class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();
        
        for (String word : words) {
            for (int j = 0; j < word.length(); j++) {
                // s ended mid-word or characters don't match
                if (i == n || s.charAt(i) != word.charAt(j)) {
                    return false;
                }
                i++;
            }
            // Matched complete words up to the end of s
            if (i == n) {
                return true;
            }
        }
        
        return false;
    }
}
