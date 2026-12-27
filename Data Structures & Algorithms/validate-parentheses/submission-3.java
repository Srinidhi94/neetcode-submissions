class Solution {
    public boolean isValid(String s) {
        Stack<Character> temp = new Stack<>();

        for (char c: s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                temp.push(c);
            } else if 
                (!temp.isEmpty() 
                && ((c == ')' && temp.peek() == '(') 
                || (c == '}' && temp.peek() == '{') 
                || (c == ']' && temp.peek() == '['))) {
                temp.pop();
            } else {
                return false;
            }
        }

        return temp.isEmpty();
    }
}
