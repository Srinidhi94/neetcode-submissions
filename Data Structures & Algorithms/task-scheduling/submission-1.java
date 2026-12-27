class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        for (char task : tasks) {
            count[task - 'A']++;
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int elem : count) {
            if (elem > 0) {
                maxHeap.offer(elem);
            }
        }

        int time = 0;
        Queue<int[]> queue = new ArrayDeque<>();

        while (!maxHeap.isEmpty() || !queue.isEmpty()) {
            time++;

            if (maxHeap.isEmpty()) {
                time = queue.peek()[1];
            } else {
                int newCount = maxHeap.poll() - 1;
                if (newCount > 0) {
                    queue.add(new int[]{newCount, time + n});
                }
            }

            if (!queue.isEmpty() && queue.peek()[1] == time) {
                maxHeap.add(queue.poll()[0]);
            }
        }

        return time;
    }
}
