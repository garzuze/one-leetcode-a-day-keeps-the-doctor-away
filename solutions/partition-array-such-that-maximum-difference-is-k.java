import java.util.Arrays;

class Solution {
    public int partitionArray(int[] nums, int k) {
        Arrays.sort(nums);
        int result = 0;
        int l = 0;
        int r = 0;
        int n = nums.length;

        while (r < n) {
            while (r < n && nums[r] - nums[l] <= k) {
                r++;
            }
            result++;
            l = r;
        }

        return result;
    }
}
