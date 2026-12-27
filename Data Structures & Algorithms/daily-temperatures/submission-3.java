class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] output = new int[temperatures.length];
        Stack<int[]> stack = new Stack<>();

        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > stack.peek()[0]) {
                int[] temp = stack.pop();
                int days = i - temp[1];
                output[temp[1]] = days;
            }
            stack.push(new int[]{temperatures[i], i});
        }

        return output;
    }
}
