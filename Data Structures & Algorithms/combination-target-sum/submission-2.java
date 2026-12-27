class Solution {
    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums);
        checkCombination(nums, 0, new ArrayList<>(), 0, target);
        return result;
    }

    private void checkCombination(int[] nums, int i, List<Integer> curr, int total, int target) {
        if (total == target) {
            result.add(new ArrayList<>(curr));
            return;
        }

        if (i >= nums.length || total > target) {
            return;
        }

        curr.add(nums[i]);
        checkCombination(nums, i, curr, total + nums[i], target);
        curr.remove(curr.size() - 1);
        checkCombination(nums, i + 1, curr, total, target);
    }
}
