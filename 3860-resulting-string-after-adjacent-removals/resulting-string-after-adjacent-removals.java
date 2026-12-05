class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            int len = stack.length();
            
            if (len > 0 && isConsecutive(stack.charAt(len - 1), current)) {
                // Remove the top character, effectively deleting the adjacent pair
                stack.deleteCharAt(len - 1);
            } else {
                stack.append(current);
            }
        }
        
        return stack.toString();
    }
    
    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}
