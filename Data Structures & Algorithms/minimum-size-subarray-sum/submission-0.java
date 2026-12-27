class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minLength = Integer.MAX_VALUE;
        int runningSum = 0;
        int l = 0;

        for (int r = 0; r < nums.length; r++) {
            runningSum += nums[r];

            while (runningSum >= target) {
                minLength = Math.min(minLength, r - l + 1);
                runningSum -= nums[l];
                l++;
            }
        }

        return (minLength == Integer.MAX_VALUE) ? 0 : minLength;
    }
}