class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Stack<Pair> stack = new Stack<>();

        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > stack.peek().value) {
                Pair temp = stack.pop();
                result[temp.index] = i - temp.index;
            }

            stack.push(new Pair(i, temperatures[i]));
        }

        return result;
    }
}

class Pair {
    int index;
    int value;

    Pair () {}
    Pair (int i, int v) {
        index = i;
        value = v;
    }
}
