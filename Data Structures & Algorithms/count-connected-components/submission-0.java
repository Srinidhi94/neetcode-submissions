class Solution {
    List<List<Integer>> adj;
    boolean[] visited;

    public int countComponents(int n, int[][] edges) {
        adj = new ArrayList<>();
        visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        int res = 0;
        for (int node = 0; node < n; node++) {
            if (!visited[node]) {
                visitAndCount(node);
                res++;
            }
        }

        return res;
    }

    private void visitAndCount(int node) {
        visited[node] = true;
        for (int neighbour : adj.get(node)) {
            if (!visited[neighbour]) {
                visitAndCount(neighbour);
            }
        }
    }
}
