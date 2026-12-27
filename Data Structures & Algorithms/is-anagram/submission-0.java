class Solution {
    public boolean isAnagram(String s, String t) {
        char[] first = s.toCharArray();
        char[] second = t.toCharArray();

        if (first.length != second.length) {
            return false;
        }

        HashMap<Character, Integer> count = new HashMap<>();
        for (int i=0; i<first.length; i++) {
            if (count.get(first[i]) != null) {
                count.put(first[i], count.get(first[i])+1);
            } else {
                count.put(first[i], 1);
            }
        }



        for (int i=0; i<second.length; i++) {
            if (count.get(second[i]) != null) {
                count.put(second[i], count.get(second[i])-1);
            } else {
                count.put(second[i], 1);
            }
        }

        for(int i=0; i<first.length; i++) {
            if (count.get(first[i]) != 0) {
                return false;
            }
        }

        return true;
    }
}
