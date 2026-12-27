class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int[][] cars = new int[n][2];
        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        Arrays.sort(cars, (a, b) -> b[0] - a[0]);

        // Stack<Double> stack = new Stack<>();
        int carFleet = 1;
        Double prevTime = (double) (target - cars[0][0]) / cars[0][1];
        for (int i = 0; i < n; i++) {
            Double time = (double) (target - cars[i][0]) / cars[i][1];
            // stack.push(time);

            // while (stack.size() >= 2 && stack.peek() <= stack.get(stack.size() - 2)) {
            //     stack.pop();
            // }

            if (time > prevTime) {
                prevTime = time;
                carFleet++;
            }
        }

        // return stack.size();
        return carFleet;
    }
}
