import java.util.HashMap;
import java.util.Map;

class Solution {
    public String minWindow(String s, String p) {
        if (s == null || p == null || p.isEmpty() || s.length() < p.length()) return "";

        Map<Character, Integer> need = new HashMap<>();
        Map<Character, Integer> have = new HashMap<>();

        for (char c : p.toCharArray()) {
            need.put(c, need.getOrDefault(c, 0) + 1);
        }

        int required = need.size();
        int left = 0, right = 0;
        int formed = 0;
        int minLen = Integer.MAX_VALUE;
        int startIdx = -1;

        while (right < s.length()) {
            char c = s.charAt(right);
            int updated = have.getOrDefault(c, 0) + 1;
            have.put(c, updated);

            Integer needed = need.get(c);
            if (needed != null && updated == needed) {
                formed++;
            }

            while (left <= right && formed == required) {
                int currLen = right - left + 1;
                if (currLen < minLen) {
                    minLen = currLen;
                    startIdx = left;
                }

                char leftChar = s.charAt(left);
                int decremented = have.get(leftChar) - 1;
                have.put(leftChar, decremented);
                Integer leftNeeded = need.get(leftChar);
                if (leftNeeded != null && decremented < leftNeeded) {
                    formed--;
                }
                left++;
            }
            right++;
        }

        return startIdx == -1 ? "" : s.substring(startIdx, startIdx + minLen);
    }
}
