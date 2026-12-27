class Solution {
    public String minWindow(String s, String t) {
        if (t.isEmpty()) return "";

        HashMap<Character, Integer> sMap = new HashMap<>();
        HashMap<Character, Integer> tMap = new HashMap<>();

        for (Character c : t.toCharArray()) {
            tMap.put(c, tMap.getOrDefault(c, 0) + 1);
        }

        int minLength = Integer.MAX_VALUE;
        int l = 0;
        int[] result = {-1, -1};
        int have = 0;
        int need = tMap.size();

        for (int r = 0; r < s.length(); r++) {
            sMap.put(s.charAt(r), sMap.getOrDefault(s.charAt(r), 0) + 1);

            if (tMap.containsKey(s.charAt(r)) && sMap.get(s.charAt(r)).equals(tMap.get(s.charAt(r)))) {
                have++;

                while (have == need) {
                    if (r - l + 1 < minLength) {
                        minLength = r - l + 1;
                        result[0] = l;
                        result[1] = r;
                    }

                    sMap.put(s.charAt(l), sMap.get(s.charAt(l)) - 1);
                    if (tMap.containsKey(s.charAt(l)) && sMap.get(s.charAt(l)) < tMap.get(s.charAt(l))) {
                        have--;
                    }
                    l++;
                }
            }
        }

        if (minLength == Integer.MAX_VALUE) return "";
        return s.substring(result[0], result[1] + 1);
    }
}
