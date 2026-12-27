class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefixArray = new int[nums.length];
        int prefix = 1;
        for (int i = 0; i < nums.length; i++) {
            prefixArray[i] = prefix;
            prefix *= nums[i];
        }

        // prefix = 48
        // [1, 2, 4, 6]
        // [1, 1, 2, 8]

        int[] postfixArray = new int[nums.length];
        int postfix = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            postfixArray[i] = postfix;
            postfix *= nums[i];
        }

        // postfix = 48
        // [1, 2, 4, 6]
        // [48, 24, 6, 1]

        int[] output = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            output[i] = prefixArray[i] * postfixArray[i];
        }

        return output;
    }
}  
