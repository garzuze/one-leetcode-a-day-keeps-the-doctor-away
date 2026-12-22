class Solution {
    public int maxDistToClosest(int[] seats) {
        int result = 0;
        int len = seats.length;
        int last = -1;

        for (int i = 0; i < len; i++) {
            if (seats[i] == 1) {
                if (last != -1) {
                    result = Math.max(result, (i - last) / 2);
                } else {
                    result = i;
                }
                last = i;
            }
        }
        
        result = Math.max(result, len - last - 1);
        return result;
    }
}
