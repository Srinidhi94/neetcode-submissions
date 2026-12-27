class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<List<Integer>> stack = new Stack<>();
        int[] result = new int[temperatures.length];

        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > stack.peek().get(1)) {
                List<Integer> pair = stack.pop();
                int oldIndex = pair.get(0);
                int oldTemperature = pair.get(1);

                result[oldIndex] = i - oldIndex;
            }

            stack.push(List.of(i, temperatures[i]));
        }

        return result;
    }
}
