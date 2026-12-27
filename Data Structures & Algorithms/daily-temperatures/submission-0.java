class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] res = new int[temperatures.length];

        for (int i = 0; i < temperatures.length; i++) {
            int count = 0;
            boolean found = false;

            for (int j = i + 1; j < temperatures.length; j++) {
                count++;
                if (temperatures[j] > temperatures[i]) {
                    found = true;
                    break;
                }
            }

            res[i] = found ? count : 0;
        }

        return res;
    }
}
