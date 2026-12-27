class Solution {
    public int findDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int output = -1;

        for (int num : nums) {
            if (!set.add(num)) {
                output = num;
            }
        }

        return output;
    }
}
