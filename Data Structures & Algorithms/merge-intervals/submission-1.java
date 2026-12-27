class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        Deque<int[]> stack = new ArrayDeque<>();

        for (int i = 0; i < intervals.length; i++) {
            int[] interval = intervals[i];

            if (!stack.isEmpty() && interval[0] <= stack.peek()[1]) {
                int[] top = stack.pop();
                stack.push(new int[]{Math.min(top[0], interval[0]), Math.max(top[1], interval[1])});
            } else {
                stack.push(interval);
            }
        }

        int[][] result = new int[stack.size()][2];
        for (int i = result.length - 1; i >= 0; i--) {
            result[i] = stack.pop();
        }
        
        return result;
    }
}
