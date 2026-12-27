class Solution {
    public int[] twoSum(int[] nums, int target) {
        List<Integer> res = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (map.get(target - nums[i]) != null) {
                res.add(map.get(target - nums[i]));
                res.add(i);
            } else {
                map.put(nums[i], i);
            }
        }

        return res.stream().mapToInt(Integer::intValue).toArray();
    }
}
