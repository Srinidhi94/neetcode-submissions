class Solution {
    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        double res = Double.MAX_VALUE;
        double totalQuantity = 0;

        double[][] workers = new double[n][2];
        for (int i = 0; i < n; i++) {
            workers[i] = new double[]{
                (double) wage[i] / quality[i], (double) quality[i]
            };
        }

        Arrays.sort(workers, Comparator.comparingDouble(a -> a[0]));
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (double[] worker : workers) {
            double ratio = worker[0];
            int q = (int) worker[1];

            maxHeap.add(q);
            totalQuantity += q;

            if (maxHeap.size() > k) {
                totalQuantity -= maxHeap.poll();
            }

            if (maxHeap.size() == k) {
                res = Math.min(res, totalQuantity * ratio);
            }
        }

        return res;
    }
}
