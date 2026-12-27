class Solution {
    public int[] twoSum(int[] nums, int target) {
        // nums[0] + nums[2] = target
        // nums[j] = target - nums[i]

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int key = target - nums[i];

            if (!map.containsKey(key)) {
                map.put(nums[i], i);
            } else {
                return new int[]{map.get(key), i};
            }
        }

        return new int[]{};
    }
}
