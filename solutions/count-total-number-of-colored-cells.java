class Solution {
    public long coloredCells(int n) {
        long factor = n + (n - 1);
        long result = (factor * factor) - ((factor - 1) * n);

        return result;
    }
}
