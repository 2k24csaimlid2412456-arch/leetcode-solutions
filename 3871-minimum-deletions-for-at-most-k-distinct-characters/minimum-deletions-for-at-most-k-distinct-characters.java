import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : s.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        if (freqMap.size() <= k) {
            return 0;
        }

        List<Integer> counts = new ArrayList<>(freqMap.values());
        Collections.sort(counts);

        int deletions = 0;
        int charsToRemove = counts.size() - k;
        for (int i = 0; i < charsToRemove; i++) {
            deletions += counts.get(i);
        }

        return deletions;
    }
}
