class Solution {
    public boolean isValid(String s) {
        HashMap<Character, Character> map = new HashMap<>();
        map.put('}', '{');
        map.put(')', '(');
        map.put(']', '[');

        Stack<Character> temp = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            if (map.containsKey(s.charAt(i))) {
                if (!temp.isEmpty() && temp.peek() == map.get(s.charAt(i))) {
                    temp.pop();
                } else {
                    return false;
                }
            } else {
                temp.push(s.charAt(i));
            }
        }

        return temp.isEmpty();
    }
}
