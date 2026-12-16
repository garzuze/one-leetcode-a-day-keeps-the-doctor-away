class Solution {
    public int longestSubarray(int[] nums) {
        int len = nums.length;
        if (len <= 2) return len;

        int curr = 2;
        int result = curr;
        int start = curr;

        while (start < len) {
            while (start < len && (nums[start - 1] + nums[start - 2]) != nums[start]) {
                start++;
            }

            while (start < len && (nums[start - 1] + nums[start - 2]) == nums[start]) {
                curr++;
                start++;
            }

            result = Math.max(result, curr);
            curr = 2;
        }

        return result;
    }
}
