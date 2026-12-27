class Solution {
    HashMap<Integer, List<Integer>> neighbours = new HashMap<>();
    HashSet<Integer> visited = new HashSet<>();

    public boolean validTree(int n, int[][] edges) {
        for (int i = 0; i < n; i++) {
            neighbours.put(i, new ArrayList<>());
        }

        for (int[] edge : edges) {
            neighbours.get(edge[0]).add(edge[1]);
            neighbours.get(edge[1]).add(edge[0]);
        }

        return checkTree(0, -1) && visited.size() == n;
    }

    private boolean checkTree(int node, int prev) {
        if (visited.contains(node)) return false;

        visited.add(node);
        for (int neighbour : neighbours.get(node)) {
            if (neighbour == prev) continue;

            if (!checkTree(neighbour, node)) return false;
        }

        return true;
    }
}
