import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] count = new int[101];
        
        for (int bulb : bulbs) {
            count[bulb]++;
        }
        
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (count[i] % 2 != 0) {
                result.add(i);
            }
        }
        
        return result;
    }
}
