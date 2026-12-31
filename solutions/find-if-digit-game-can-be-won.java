class Solution {
    public boolean canAliceWin(int[] nums) {
        int singleAcc = 0;
        int doubleAcc = 0;
        int elseAcc = 0;

        for (int num : nums) {
            if (num <= 9) {
                singleAcc += num;
            } else if (num >= 10 && num <= 99) {
                doubleAcc += num;
            } else {
                elseAcc += num;
            }
        }

        return singleAcc > (doubleAcc + elseAcc) || doubleAcc > (singleAcc + elseAcc);
    }
}
