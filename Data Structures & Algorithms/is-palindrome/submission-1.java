class Solution {
    public boolean isPalindrome(String s) {
        char[] strArray = s.toCharArray();
        int i = 0;
        int j = strArray.length - 1;

        while (i<j) {
            if (!isAlphaNumeric(strArray[i])) {
                i++;
            } else if (!isAlphaNumeric(strArray[j])) {
                j--;
            } else if (
                Character.toLowerCase(strArray[i]) != Character.toLowerCase(strArray[j])
            ) {
                return false;
            } else {
                i++;
                j--;
            }
        }

        return true;
    }

    public boolean isAlphaNumeric(char c) {
        return (c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z' || c >= '0' && c <= '9');
    }
}
