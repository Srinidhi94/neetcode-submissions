class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Pair<Integer, Integer>> stack = new Stack<>();
        int[] result = new int[temperatures.length];

        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > stack.peek().key) {
                Pair<Integer, Integer> pair = stack.pop();
                int oldIndex = pair.value;
                result[oldIndex] = i - oldIndex;
            }

            stack.push(new Pair<>(temperatures[i], i));
        }

        return result;
    }
}

class Pair<K, V> {
    K key;
    V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }
}
