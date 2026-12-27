class Solution {
    public int[] twoSum(int[] nums, int target) {
       HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer> output = new ArrayList<>();

        for (int i=0; i<nums.length; i++) {
            if (map.get(nums[i]) != null) {
                output.add(map.get(nums[i]));
                output.add(i);
            } else {
                map.put(target - nums[i], i);
            }
        }

        return output.stream().mapToInt(Integer::intValue).toArray();
    }
}
