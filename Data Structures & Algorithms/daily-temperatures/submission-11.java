class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Pair> stack = new Stack<>();
        int[] result = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > stack.peek().temperature) {
                Pair pair = stack.pop();
                int oldIndex = pair.index;

                result[oldIndex] = i - oldIndex;
            }
            stack.push(new Pair(i, temperatures[i]));
        }

        return result;
    }
}

class Pair {
    int index;
    int temperature;

    public Pair(int index, int temperature) {
        this.index = index;
        this.temperature = temperature;
    }
}
