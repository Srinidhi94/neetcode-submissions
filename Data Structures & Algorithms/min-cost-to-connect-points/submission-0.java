class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length, node = 0;
        HashMap<Integer, List<int[]>> adj = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int x1 = points[i][0];
            int y1 = points[i][1];

            for (int j = i + 1; j < n; j++) {
                int x2 = points[j][0];
                int y2 = points[j][1];

                int dist = Math.abs(x1 - x2) + Math.abs(y1 - y2);

                adj.putIfAbsent(i, new ArrayList<>());
                adj.putIfAbsent(j, new ArrayList<>());
                adj.get(i).add(new int[]{dist, j});
                adj.get(j).add(new int[]{dist, i});
            }
        }

        int res = 0;
        HashSet<Integer> visited = new HashSet<>();
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        minHeap.offer(new int[]{0, 0});

        while (visited.size() < n) {
            int[] curr = minHeap.poll();
            int cost = curr[0];
            int i = curr[1];

            if (visited.contains(i)) {
                continue;
            }
            visited.add(i);

            res += cost;

            for (int[] neighbour : adj.getOrDefault(i, Collections.emptyList())) {
                int neighbourCost = neighbour[0];
                int neighbourIndex = neighbour[1];

                if (!visited.contains(neighbourIndex)) {
                    minHeap.offer(new int[]{neighbourCost, neighbourIndex});
                }
            }
        }

        return res;
    }
}
