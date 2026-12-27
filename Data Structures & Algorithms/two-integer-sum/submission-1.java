class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] output = new int[2];
        // for (int i=0; i<nums.length; i++) {
        //     int diff = target - nums[i];
        //     for (int j = i+1; j<nums.length; j++) {
        //         if (nums[j] == diff) {
        //             output[0] = i;
        //             output[1] = j;
        //             break;
        //         }
        //     }
        // }
        // return output;

        // target = 11
        // nums = [4,5,6]
        // map:
        // 4:0
        // 5:1
        // 6:2

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i=0; i<nums.length; i++) {
            if (map.get(target - nums[i]) == null) {
                map.put(nums[i], i);
            } else {
                output[0] = map.get(target - nums[i]);
                output[1] = i;
            }
        }

        return output;
    }
}
