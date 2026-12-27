class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int maxFrequency = 0;
        int l = 0;
        int windowLength = 0;

        for (int r = 0; r < s.length(); r++) {
            int newValue = map.getOrDefault(s.charAt(r), 0) + 1;
            map.put(s.charAt(r), newValue);

            maxFrequency = Math.max(maxFrequency, newValue);

            windowLength = r - l + 1;
            if ((windowLength - maxFrequency) > k) {
                map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                l++;
                windowLength--;
            }
        }

        return windowLength;
    }
}
