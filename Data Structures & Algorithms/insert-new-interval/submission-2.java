class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> mergedArray = new ArrayList<>();

        for (int i = 0; i < intervals.length; i++) {
            int[] interval = intervals[i];

            if (newInterval[1] < interval[0]) {
                mergedArray.add(newInterval);
                newInterval = interval;
            } else if (interval[1] < newInterval[0]) {
                mergedArray.add(interval);
            } else {
                newInterval[0] = Math.min(newInterval[0], interval[0]);
                newInterval[1] = Math.max(newInterval[1], interval[1]);
            }
        }

        mergedArray.add(newInterval);

        int[][] result = new int[mergedArray.size()][2];
        for (int i = 0; i < result.length; i++) {
            result[i] = mergedArray.get(i);
        }

        return result;
    }
}
