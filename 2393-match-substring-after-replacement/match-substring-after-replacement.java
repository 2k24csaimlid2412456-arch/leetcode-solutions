class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // ASCII characters ('0'-'9', 'A'-'Z', 'a'-'z') fit within 128
        boolean[][] canReplace = new boolean[128][128];
        
        // Every character can match itself (0 replacements)
        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }
        
        // Populate allowed one-step replacements from mappings
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }
        
        int n = s.length();
        int m = sub.length();
        
        // Slide the window of length m across string s
        for (int i = 0; i <= n - m; i++) {
            boolean isMatch = true;
            for (int j = 0; j < m; j++) {
                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);
                
                // Check if subChar can remain itself or transform into sChar
                if (!canReplace[subChar][sChar]) {
                    isMatch = false;
                    break;
                }
            }
            if (isMatch) {
                return true;
            }
        }
        
        return false;
    }
}
