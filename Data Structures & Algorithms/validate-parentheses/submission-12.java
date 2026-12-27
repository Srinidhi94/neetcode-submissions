class Solution {
    public boolean isValid(String s) {
        HashMap<Character, Character> map = new HashMap<>();
        map.put('}', '{');
        map.put(')', '(');
        map.put(']', '[');

        Stack<Character> temp = new Stack<>();

        for (Character c : s.toCharArray()) {
            if (map.containsKey(c)) {
                if (!temp.isEmpty() && temp.peek() == map.get(c)) {
                    temp.pop();
                } else {
                    return false;
                }
            } else {
                temp.push(c);
            }
        };

        return temp.isEmpty();
    }
}
