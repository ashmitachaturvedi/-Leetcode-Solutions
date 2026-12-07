class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // 1. Prefer placing a bucket to the right (i + 1)
                // This can potentially feed another hamster at (i + 2)
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 2; // Skip the bucket at (i + 1) and a potential hamster at (i + 2)
                } 
                // 2. Otherwise, place a bucket to the left (i - 1)
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // 3. Impossible to feed this hamster
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}
