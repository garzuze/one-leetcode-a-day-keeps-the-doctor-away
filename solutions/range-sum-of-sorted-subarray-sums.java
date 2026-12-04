import java.util.Arrays;

class Solution {
    
    private static final int MOD = 1000000007;

    public int rangeSum(int[] nums, int n, int left, int right) {
        long[] sumArray = new long[n * (n + 1) / 2];
        int k = 0;
        for (int i = 0; i < n; i++) {
            long curr = 0L;
            for (int j = i; j < n; j++) {
                curr += nums[j];
                sumArray[k] = curr;
                k++;
            }
        }

        Arrays.sort(sumArray);
        long result = 0L;

        for (int i = left - 1; i < right; i++) {
            result = (result + sumArray[i]) % MOD;
        }

        return (int) result;
    }
}
