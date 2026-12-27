class Solution {
    public boolean isValid(String s) {
        HashMap<Character, Character> configMap = new HashMap<>();
        configMap.put('}', '{');
        configMap.put(']', '[');
        configMap.put(')', '(');

        Stack<Character> temp = new Stack<>();
        for (Character c : s.toCharArray()) {
            if (!configMap.containsKey(c) ) {
                temp.push(c);
            } else if (!temp.isEmpty() && temp.peek() == configMap.get(c)) {
                temp.pop();
            } else {
                return false;
            }
        }

        return temp.isEmpty();
    }
}
