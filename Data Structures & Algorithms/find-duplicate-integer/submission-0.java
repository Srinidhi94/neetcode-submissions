class Solution {
    public int findDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int output = 0;

        for (int num : nums) {
            if (!set.add(num)) {
                output = num;
            }
        }

        return output;
    }
}
