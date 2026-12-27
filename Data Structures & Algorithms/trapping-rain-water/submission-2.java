class Solution {
    public int trap(int[] height) {
        if (height.length == 0) return 0;

        int[] maxLeft = new int[height.length];
        int[] maxRight = new int[height.length];
        
        maxLeft[0] = height[0];
        for (int i = 1; i < height.length; i++) {
            if (maxLeft[i-1] > height[i]) {
                maxLeft[i] = maxLeft[i-1];
            } else {
                maxLeft[i] = height[i];
            }
        }

        maxRight[height.length - 1] = height[height.length - 1];
        for (int j = height.length - 2; j >= 0; j--) {
            if (maxRight[j+1] > height[j]) {
                maxRight[j] = maxRight[j+1];
            } else {
                maxRight[j] = height[j];
            }
        }

        int output = 0;
        for (int k = 0; k < height.length; k++) {
            output += Math.min(maxLeft[k], maxRight[k]) - height[k];
        }

        return output;
    }
}
