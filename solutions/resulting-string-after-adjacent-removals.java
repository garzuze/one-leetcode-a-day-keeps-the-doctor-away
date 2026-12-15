class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s);
        int l = 0;

        while (l < sb.length() - 1) {
            if (isConsecutive(sb.charAt(l), sb.charAt(l + 1))) {
                sb.delete(l, l + 2);
                l = Math.max(0, l - 1);
            } else {
                l++;
            }
            
        }

        return sb.toString();
    }

    boolean isConsecutive(char a, char b) {
        return (Math.abs(a - b) % 24) == 1;
    }
}
