class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        if (n == 1) return 0;
        long[] left = new long[n];
        long[] right = new long[n];
        long[] diff = new long[n];
        long minDiff = Long.MAX_VALUE;
        long acc = 0L;

        for (int i = 0; i < n; i++) {
            acc += nums[i];
            left[i] = acc;
        }

        acc = 0L;

        for (int i = n - 1; i >= 0; i--) {
            acc += nums[i];
            right[i] = acc;
        }


        for (int i = 0; i < n; i++) {
            long first = left[i] / (i + 1);
            long last = 0;

            if (i < n - 1) {
                last = (right[i + 1] / (n - 1 - i));
            }

            diff[i] = Math.abs(first - last);
            minDiff = Math.min(minDiff, diff[i]);
        }

        for (int i = 0; i < n; i++) {
            if (diff[i] == minDiff) {
                return i;
            }
        }

        return -1;
    }
}
