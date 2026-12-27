class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character, Integer> s1Map = new HashMap<>();
        for (Character c : s1.toCharArray()) {
            s1Map.put(c, s1Map.getOrDefault(c, 0) + 1);
        }

        int need = s1Map.size();
        for (int i = 0; i < s2.length(); i++) {
            HashMap<Character, Integer> s2Map = new HashMap<>();
            int curr = 0;
            for (int j = i; j < s2.length(); j++) {
                char c = s2.charAt(j);
                s2Map.put(c, s2Map.getOrDefault(c, 0) + 1);

                if (s1Map.getOrDefault(c, 0) < s2Map.get(c)) {
                    break;
                }

                if (s1Map.getOrDefault(c, 0) == s2Map.get(c)) {
                    curr++;
                }

                if (curr == need) return true;
            }
        }

        return false;
    }
}
