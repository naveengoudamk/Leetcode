class Solution {
    public int minimumBuckets(String hamsters) {
        int buckets = 0;
        int n = hamsters.length();
        
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // 1. Prefer placing a bucket on the right (index i + 1) to potentially feed i + 2
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 2; // Skip index i + 1 (bucket) and i + 2 (already fed if it's a hamster)
                } 
                // 2. Otherwise, place a bucket on the left (index i - 1)
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // 3. No adjacent empty spaces available
                else {
                    return -1;
                }
            }
        }
        
        return buckets;
    }
}
