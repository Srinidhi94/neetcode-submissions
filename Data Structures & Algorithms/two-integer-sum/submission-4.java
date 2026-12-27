class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> temp = new HashMap<>();
        List<Integer> output = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            if (temp.containsKey(target - nums[i])) {
                output.add(temp.get(target - nums[i]));
                output.add(i);
            } else {
                temp.put(nums[i], i);
            }
        }

        return output.stream().mapToInt(Integer::intValue).toArray();
    }
}
