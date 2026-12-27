class Solution {
    public boolean isValid(String s) {
        Stack<Character> temp = new Stack<>();
        HashMap<Character, Character> braceMap = new HashMap<>();
        braceMap.put(')', '(');
        braceMap.put('}', '{');
        braceMap.put(']', '[');

        for (char c: s.toCharArray()) {
            if (braceMap.containsKey(c)) {
                if (!temp.isEmpty() && temp.peek() == braceMap.get(c)) {
                    temp.pop();
                } else {
                    return false;
                }
            } else {
                temp.push(c);
            }
        }

        return temp.isEmpty();
    }
}
