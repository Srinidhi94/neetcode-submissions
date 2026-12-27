class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        checkRoute(nums, target, curr, 0);
        return res;
    }

    public void checkRoute(int[] nums, int target, List<Integer> curr, int i) {
        if (target == 0) {
            res.add(new ArrayList(curr));
            return;
        }

        if (target < 0 || i >= nums.length) return;

        curr.add(nums[i]);
        checkRoute(nums, target - nums[i], curr, i);
        curr.remove(curr.size() - 1);
        checkRoute(nums, target, curr, i + 1);
    }
}
