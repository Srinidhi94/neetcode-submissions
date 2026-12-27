class Solution {
    public boolean isPalindrome(String s) {
        char[] temp = s.toCharArray();
        int l = 0;
        int r = s.length() - 1;

        while (l < r) {
            if (!isAlphaNumeric(temp[l])) {
                l++;
            } else if (!isAlphaNumeric(temp[r])) {
                r--;
            } else if (Character.toLowerCase(temp[l]) != Character.toLowerCase(temp[r])) {
                return false;
            } else {
                l++;
                r--;
            }
        }

        return true;
    }

    public boolean isAlphaNumeric(char c) {
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9');
    }
}
