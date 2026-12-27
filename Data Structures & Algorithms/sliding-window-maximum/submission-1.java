class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> queue = new ArrayDeque<>();
        int[] output = new int[nums.length - k + 1];
        int l = 0;
        int r = 0;
        
        while (r < nums.length) {
            while (!queue.isEmpty() && nums[queue.getLast()] < nums[r]) {
                queue.removeLast();
            }

            queue.addLast(r);
            
            if (l > queue.getFirst()) {
                queue.removeFirst();
            }

            if ((r + 1) >= k) {
                output[l] = nums[queue.getFirst()];
                l++;
            }

            r++;
        }

        return output;
    }
}
