class Solution {
    public boolean isValid(String s) {
        int open = 0;
        for (Character c : s.toCharArray()) {
            open += c == '(' ? 1 : -1;
            if (open < 0) return false;
        }

        return open == 0;
    }

    public void dfs(String s, List<String> result, int n) {
        if (s.length() == n * 2) {
            if (isValid(s)) result.add(s);
            return;
        }

        dfs(s + '(', result, n);
        dfs(s + ')', result, n);
    }

    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        dfs("", result, n);
        return result;
    }
}
