import java.util.Map;
import java.util.Map.Entry;
import java.util.HashMap;

class Solution {
    public int minOperations(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        int result = 0;

        for (int n : nums) {
            count.put(n, count.getOrDefault(n, 0) + 1);
        }

        for (Entry<Integer, Integer> e : count.entrySet()) {
            int freq = e.getValue();
            if (freq == 1) return -1;
            result += (freq + 2) / 3;
        }

        return result;
    }
}
