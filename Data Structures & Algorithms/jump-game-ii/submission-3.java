class Solution {
    HashMap<Integer, Integer> cache = new HashMap<>();

    public int jump(int[] nums) {
        return jumpFrom(nums, 0);
    }

    private int jumpFrom(int[] nums, int i) {
        if (cache.containsKey(i)) {
            return cache.get(i);
        }

        if (i == nums.length - 1) {
            return 0;
        }

        int result = 1000000;
        if (nums[i] == 0) {
            return result;
        }

        int end = Math.min(nums.length - 1, i + nums[i]);
        for (int j = i + 1; j <= end; j++) {
            result = Math.min(result, 1 + jumpFrom(nums, j));
        }

        cache.put(i, result);
        return result;
    }
}
