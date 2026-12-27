class Solution {
    public int findMin(int[] nums) {
        int l = 0;
        int r = nums.length - 1;
        int minimum = nums[0];

        while (l <= r) {
            if (nums[l] < nums[r]) {
                minimum = Math.min(minimum, nums[l]);
                break;
            }

            int mid = l + (r - l) / 2;
            minimum = Math.min(minimum, nums[mid]);

            if (nums[mid] >= nums[l]) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        return minimum;
    }
}
