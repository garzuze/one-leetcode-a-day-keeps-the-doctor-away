class Solution {
    public boolean isArraySpecial(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            int n1 = nums[i];
            int n2 = nums[i + 1];

            if (n1 % 2 == 0 && n2 % 2 == 0) {
                return false;
            }
            if (n1 % 2 == 1 && n2 % 2 == 1) {
                return false;
            }
        }

        return true;
    }
}
