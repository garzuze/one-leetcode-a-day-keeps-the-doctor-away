class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int i = 0;
        int curr = 0;
        int zeroCount = 0;
        int result = 0;
        int j = 0;

        while (i < n) {
            curr = 0;
            zeroCount = 0;
            j = i;

            while (i < n && nums[i] == 1 && zeroCount <= 1) {
                curr++;
                i++;
                if (i < n && nums[i] == 0) {
                    zeroCount++;
                    i++;
                }
            }

            if (curr == n) return n - 1;

            i = j + 1;

            result = Math.max(result, curr);
        }

        return result;
    }
}
