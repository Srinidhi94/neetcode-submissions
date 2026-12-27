class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1 == "") return false;

        HashMap<Character, Integer> s1Map = new HashMap<>();
        for (char c : s1.toCharArray()) {
            s1Map.put(c, s1Map.getOrDefault(c, 0) + 1);
        }

        int need = s1Map.size();
        for (int i = 0; i < s2.length(); i++) {
            HashMap<Character, Integer> s2Map = new HashMap<>();
            int have = 0;

            for (int j = i; j < s2.length(); j++) {
                char c = s2.charAt(j);
                s2Map.put(c, s2Map.getOrDefault(c, 0) + 1);

                if (s2Map.get(c) > s1Map.getOrDefault(c, 0)) {
                    break;
                }

                if (s2Map.get(c).equals(s1Map.getOrDefault(c, 0))) {
                    have++;
                }

                if (have == need) return true;
            }
        }

        return false;
    }
}
