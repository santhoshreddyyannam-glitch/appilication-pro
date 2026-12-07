class Solution {
    public String frequencySort(String s) {
        int[] f = new int[128];
        for (char c : s.toCharArray()) f[c]++;
        StringBuilder sb = new StringBuilder();
        while (sb.length() < s.length()) {
            int max = 0;
            for (int i = 1; i < 128; i++) if (f[i] > f[max]) max = i;
            for (int k = f[max]; k > 0; k--) sb.append((char) max);
            f[max] = 0;
        }
        return sb.toString();
    }
}