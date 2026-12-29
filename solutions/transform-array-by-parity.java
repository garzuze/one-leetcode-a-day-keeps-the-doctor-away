class Solution {
    public int[] transformArray(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        int even = 0;
        int odd = 0;

        for (int num : nums) {
            if (num % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        for (int i = 0; i < even; i++) {
            res[i] = 0;
        }

        for (int i = even; i < even + odd; i++) {
            res[i] = 1;
        }

        return res;
    }
}
