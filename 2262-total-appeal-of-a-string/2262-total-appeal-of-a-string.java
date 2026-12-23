import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long totalAppeal = 0;
        
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        
        for (int i = 0; i < n; i++) {
            int charIndex = s.charAt(i) - 'a';
            int prev = lastSeen[charIndex];
            
            long leftChoices = i - prev;
            long rightChoices = n - i;
            
            totalAppeal += leftChoices * rightChoices;
            
            lastSeen[charIndex] = i;
        }
        
        return totalAppeal;
    }
}
