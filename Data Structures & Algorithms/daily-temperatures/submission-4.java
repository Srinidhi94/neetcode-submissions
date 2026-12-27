class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] output = new int[temperatures.length];
        Stack<Pair> stack = new Stack<>();

        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > stack.peek().value) {
                Pair pair = stack.pop();
                output[pair.index] = i - pair.index;
            }
            stack.push(new Pair(i, temperatures[i]));
        }

        return output;
    }
}

class Pair {
    int index;
    int value;

    Pair(int i, int v) {
        index = i;
        value = v;
    }
}
