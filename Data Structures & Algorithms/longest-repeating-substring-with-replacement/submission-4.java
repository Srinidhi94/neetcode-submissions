class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();

        int l = 0;
        int maxFreq = 0;
        int windowLength = 0;

        // windowLength - maxFreq <= k
        // valid window

        for (int r = 0; r < s.length(); r++) {
            int newFreq = map.getOrDefault(s.charAt(r), 0) + 1;
            map.put(s.charAt(r), newFreq);
            maxFreq = Math.max(maxFreq, newFreq);
            windowLength = r - l + 1;

            if (windowLength - maxFreq > k) {
                map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                l++;
                windowLength--;
            }
        }

        return windowLength;
    }
}
