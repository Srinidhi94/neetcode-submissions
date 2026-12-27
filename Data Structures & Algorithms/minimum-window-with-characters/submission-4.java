class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character, Integer> sMap = new HashMap<>();
        HashMap<Character, Integer> tMap = new HashMap<>();
        
        for (char c : t.toCharArray()) {
            tMap.put(c, tMap.getOrDefault(c, 0) + 1);
        }

        int[] result = {-1, -1};
        int need = tMap.size();
        int have = 0;

        int minLength = Integer.MAX_VALUE;
        int l = 0;
        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            sMap.put(c, sMap.getOrDefault(c, 0) + 1);

            if (tMap.containsKey(c) && tMap.get(c).equals(sMap.get(c))) {
                have++;

                while (have == need) {
                    if (r - l + 1 < minLength) {
                        minLength = r - l + 1;
                        result[0] = l;
                        result[1] = r;
                    }

                    c = s.charAt(l);
                    sMap.put(c, sMap.get(c) - 1);
                    if (tMap.containsKey(c) && sMap.get(c) < tMap.get(c)) {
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
