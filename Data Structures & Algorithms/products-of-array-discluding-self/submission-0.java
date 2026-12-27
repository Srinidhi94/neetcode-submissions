class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        Arrays.fill(result, 1);
        // [1,1,1,1]

        int prefix = 1;
        for (int i = 0; i<nums.length; i++) {
            result[i] = prefix;
            prefix = prefix*nums[i];
        }
        // result = [1, 1, 2, 8, 48]
        // postfix: 1
        int postfix = 1;
        for (int j = nums.length - 1; j>=0; j--) {
            result[j] = result[j]*postfix;
            postfix = postfix*nums[j];
        }

        // [1, 1, 2, 8, 48]

        return result;
    }
}  
