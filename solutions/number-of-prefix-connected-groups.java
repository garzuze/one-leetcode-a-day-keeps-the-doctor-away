import java.util.Map;
import java.util.HashMap;

class Solution {
    public int prefixConnected(String[] words, int k) {
        Map<String, Integer> count = new HashMap<>();
        int result = 0;

        for (String w : words) {
            if (w.length() >= k) {
                String key = w.substring(0, k);
                count.put(key, count.getOrDefault(key, 0) + 1);
            }
        }

        for (Map.Entry<String, Integer> e : count.entrySet()) {
            if (e.getValue() >= 2) {
                result++;
            }
        }

        return result;
    }
}
