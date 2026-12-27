public class Solution {
    Map<Integer, Boolean> cache = new HashMap<>();

    public boolean canJump(int[] nums) {
        return jumpFrom(nums, 0);
    }

    private boolean jumpFrom(int[] nums, int i) {
        if (cache.containsKey(i)) {
            return cache.get(i);
        }

        if (i == nums.length - 1) {
            return true;
        }

        if (nums[i] == 0) {
            return false;
        }

        int end = Math.min(nums.length - 1, i + nums[i]);
        for (int j = i + 1; j <= end; j++) {
            if (jumpFrom(nums, j)) {
                cache.put(i, true);
                return true;
            }
        }

        cache.put(i, false);
        return false;
    }
}