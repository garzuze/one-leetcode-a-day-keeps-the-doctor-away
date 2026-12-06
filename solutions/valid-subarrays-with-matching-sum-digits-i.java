class Solution {
    public int countValidSubarrays(int[] nums, int x) {
        int result = 0;

        for (int i = 0; i < nums.length; i++) {
            long sum = 0L;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (isSumValid(sum, x)) {
                    result++;
                }
            }
        }

        return result;
    }

    boolean isSumValid(long n, int x) {
        long lastDigit = n % 10;
        long firstDigit = 0L;

        while (n > 0) {
            firstDigit = n;
            n /= 10;
        }

        return lastDigit == x && firstDigit == x;
    }
 }
