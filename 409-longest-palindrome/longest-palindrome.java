class Solution {
    public int longestPalindrome(String s) {
        int[] f = new int[128];
        int pairs = 0;
        for (char c : s.toCharArray()) {
            if (++f[c] % 2 == 0) pairs += 2;
        }
        return pairs < s.length() ? pairs + 1 : pairs;
    }
}