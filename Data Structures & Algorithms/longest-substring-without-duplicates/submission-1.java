class Solution {
    public int lengthOfLongestSubstring(String s) {
        java.util.HashSet<Character> set = new java.util.HashSet<>();
        int left = 0, max = 0;

        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right)))
                set.remove(s.charAt(left++));

            set.add(s.charAt(right));
            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}