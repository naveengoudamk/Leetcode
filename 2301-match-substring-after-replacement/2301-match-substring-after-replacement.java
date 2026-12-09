class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        
        boolean[][] canReplace = new boolean[128][128];
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }
        
        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            
            for (int j = 0; j < m; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                
                if (sChar != subChar && !canReplace[subChar][sChar]) {
                    match = false;
                    break;
                }
            }
            
            if (match) {
                return true;
            }
        }
        
        return false;
    }
}
