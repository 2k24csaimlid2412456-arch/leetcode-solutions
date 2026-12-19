class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        
        for (String word : words) {
            sb.append(word);
            
            // If the current concatenated string matches s, return true
            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
            
            // If it's already longer than s, it can never match
            if (sb.length() > s.length()) {
                return false;
            }
        }
        
        return false;
    }
}
