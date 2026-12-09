class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        
        // canMap[oldChar][newChar] is true if oldChar can be replaced by newChar
        boolean[][] canMap = new boolean[128][128];
        for (char[] pair : mappings) {
            canMap[pair[0]][pair[1]] = true;
        }
        
        // Check every possible starting index in s
        for (int start = 0; start <= n - m; start++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char sc = s.charAt(start + j);
                char pc = sub.charAt(j);
                
                if (sc != pc && !canMap[pc][sc]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }
        
        return false;
    }
}
