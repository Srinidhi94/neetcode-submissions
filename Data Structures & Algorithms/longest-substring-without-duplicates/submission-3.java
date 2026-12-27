class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        int longest = 0;

        HashSet<Character> temp = new HashSet<>();

        for (int r = 0; r < s.length(); r++) {
            while (temp.contains(s.charAt(r))) {
                temp.remove(s.charAt(l));
                l++;
            }

            temp.add(s.charAt(r));
            longest = Math.max(longest, r - l + 1);
        }

        return longest;
    }
}
