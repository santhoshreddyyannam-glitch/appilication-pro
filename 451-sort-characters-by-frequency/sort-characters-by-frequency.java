import java.util.*;

class Solution {
    public String frequencySort(String s) {
        int[] freq = new int[128];
        for (char c : s.toCharArray()) freq[c]++;
        StringBuilder sb = new StringBuilder();
        s.chars().boxed()
        .sorted((a, b) -> freq[b] != freq[a] ? freq[b] - freq[a] : a - b)
        .forEach(c -> sb.append((char) (int) c));
        return sb.toString();
    }
}