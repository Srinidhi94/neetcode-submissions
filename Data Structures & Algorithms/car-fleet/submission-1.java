class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int carCount = position.length;
        int[][] cars = new int[carCount][2];

        for (int i = 0; i < position.length; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        Arrays.sort(cars, (a, b) -> Integer.compare(b[0], a[0]));

        int carFleet = 0;
        Deque<Double> arrivalTimes = new ArrayDeque<>();
        for (int[] car : cars) {
            int carPosition = car[0];
            int carSpeed = car[1];

            double arrivalTime = (double) (target - carPosition) / carSpeed;

            if (arrivalTimes.isEmpty() || arrivalTime > arrivalTimes.peek()) {
                arrivalTimes.push(arrivalTime);
            }
        }

        return arrivalTimes.size();
    }
}
