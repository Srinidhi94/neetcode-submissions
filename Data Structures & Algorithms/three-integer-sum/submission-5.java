class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        List<List<Integer>> results = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i-1]) continue;

            int l = i + 1;
            int r = nums.length - 1;

            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];

                if (sum > 0) {
                    r--;
                } else if (sum < 0) {
                    l++;
                } else {
                    List<Integer> eachResult = new ArrayList<>();
                    eachResult.add(nums[i]);
                    eachResult.add(nums[l]);
                    eachResult.add(nums[r]);
                    results.add(eachResult);
                    
                    l++;
                    while (nums[l] == nums[l-1] && l < r) {
                        l++;
                    }
                }
            }
        }

        return results;
    }
}
