class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] counts = new int[26];
        for (Character c : tasks) {
            counts[c - 'A']++;
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int count : counts) {
            if (count > 0) {
                maxHeap.offer(count);
            }
        }

        int cycle = 0;
        Queue<int[]> queue = new ArrayDeque<>();
        while (!maxHeap.isEmpty() || !queue.isEmpty()) {
            cycle++;

            if (maxHeap.isEmpty()) {
                cycle = queue.peek()[1];
            } else {
                int count = maxHeap.poll() - 1;
                if (count > 0) {
                    queue.add(new int[]{count, cycle + n});
                }
            }

            if (!queue.isEmpty() && queue.peek()[1] == cycle) {
                maxHeap.offer(queue.poll()[0]);
            }
        }

        return cycle;
    }
}
