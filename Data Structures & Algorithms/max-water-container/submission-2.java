class Solution {
    public int maxArea(int[] heights) {
        int first = 0;
        int last = heights.length - 1;
        int maxArea = 0;

        while (first < last) {
            int unitArea = (last - first)*Math.min(heights[first], heights[last]);
            maxArea = Math.max(maxArea, unitArea);
            
            if (heights[first] < heights[last]) {
                first++;
            } else {
                last--;
            }
        }

        return maxArea;
    }
}
