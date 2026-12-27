class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> mergedArray = new ArrayList<>();
        int[] prev = intervals[0];

        for (int i = 1; i < intervals.length; i++) {
            int[] interval = intervals[i];
            if (interval[0] <= prev[1]) {
                prev[1] = Math.max(prev[1], interval[1]);
            } else {
                mergedArray.add(prev);
                prev = interval; 
            }
        }

        mergedArray.add(prev);

        int[][] result = new int[mergedArray.size()][2];
        for (int i = 0; i < result.length; i++) {
            result[i] = mergedArray.get(i);
        }

        return result;
    }
}
