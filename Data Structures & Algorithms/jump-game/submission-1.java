class Solution {
    public boolean canJump(int[] nums) {
        HashMap<Integer, Boolean> memo = new HashMap<>();
        return checkValidJumpPath(nums, 0, memo);
    }

    private boolean checkValidJumpPath(int[] nums, int index, HashMap<Integer, Boolean> memo) {
        if (memo.containsKey(index)) {
            return memo.get(index);
        }

        if (index == nums.length - 1) {
            return true;
        }

        if (nums[index] == 0) {
            return false;
        }

        int end = Math.min(nums.length, index + nums[index] + 1);

        for (int j = index + 1; j < end; j++) {
            if (checkValidJumpPath(nums, j, memo)) {
                memo.put(index, true);
                return true;
            }
        }

        memo.put(index, false);
        return false;
    }
}
