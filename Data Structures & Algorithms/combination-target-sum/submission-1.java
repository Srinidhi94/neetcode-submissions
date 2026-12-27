class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        res = new ArrayList<>();
        Arrays.sort(nums);
        List<Integer> curr = new ArrayList<>();
        checkRoute(nums, target, curr, 0, 0);
        return res;
    }

    public void checkRoute(int[] nums, int target, List<Integer> curr, int i, int total) {
        if (total == target) {
            res.add(new ArrayList(curr));
            return;
        }

        for (int j = i; j < nums.length; j++) {
            if (total +  nums[j] > target) {
                return;
            }

            curr.add(nums[j]);
            checkRoute(nums, target, curr, j, total + nums[j]);
            curr.remove(curr.size() - 1);
        }
    }
}
