class Solution {
    public boolean isValid(String s) {
        // String - "[{()}]"
        // output to be true

        // String - "[{]"
        // output to be false

        HashMap<Character, Character> configMap = new HashMap<>();
        Stack<Character> temp = new Stack<>();
        configMap.put(']', '[');
        configMap.put('}', '{');
        configMap.put(')', '(');

        for (char c : s.toCharArray()) {
            if (!temp.isEmpty() && configMap.get(c) != null) {
                if (temp.peek() != configMap.get(c)) {
                    return false;
                } else {
                    temp.pop();
                }
            } else {
                temp.push(c);
            }
        }

        return temp.isEmpty();
    }
}
