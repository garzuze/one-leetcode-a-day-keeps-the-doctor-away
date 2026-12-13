import java.util.List;
import java.util.ArrayList;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> result = new ArrayList<>(bulbs.size());
        boolean[] on = new boolean[101];

        for (Integer b : bulbs) {
            on[b] = !on[b];
        }

        for (int i = 0; i < 101; i++) {
            if (on[i]) {
                result.add(i);
            }
        }

        return result;
    }
}
