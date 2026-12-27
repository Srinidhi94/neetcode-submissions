class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] output = new int[nums.length];
        Arrays.fill(output, 1);

        int prefix = 1;
        for (int i = 0; i<nums.length; i++) {
            output[i] *= prefix;
            prefix *= nums[i];
        }

        // [1, 1, 2, 8]

        int postfix = 1;
        for (int j = nums.length - 1; j>=0; j--) {
            output[j] *= postfix;
            postfix *= nums[j];
        }

        return output;
    }
}  
