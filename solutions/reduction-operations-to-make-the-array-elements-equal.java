import java.util.Arrays;

class Solution {
    public int reductionOperations(int[] nums) {
        int result = 0;
        Arrays.sort(nums);
        int i = nums.length - 1;

        while (i >= 1) {
            while (i > 0 && nums[i] == nums[i - 1]) {
                i--;
            }
            int prevIdx = i - 1;
            if (i < nums.length && i > 0 && nums[i] > nums[prevIdx]) {
                result += nums.length - i;
            }
            i = prevIdx;
        }

        return result;
    }
}
