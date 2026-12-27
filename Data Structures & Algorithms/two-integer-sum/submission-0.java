class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] output = new int[2];
        for (int i=0; i<nums.length; i++) {
            int diff = target - nums[i];
            for (int j = i+1; j<nums.length; j++) {
                if (nums[j] == diff) {
                    output[0] = i;
                    output[1] = j;
                    break;
                }
            }
        }
        return output;
    }
}
