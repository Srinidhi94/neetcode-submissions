class Solution {
    private final Map<String, PriorityQueue<String>> adj = new HashMap<>();
    private final LinkedList<String> res = new LinkedList<>();

    public List<String> findItinerary(List<List<String>> tickets) {
        for (List<String> t : tickets)
            adj.computeIfAbsent(t.get(0), k -> new PriorityQueue<>()).offer(t.get(1));
        dfs("JFK");
        return res;
    }

    private void dfs(String airport) {
        PriorityQueue<String> dests = adj.get(airport);
        while (dests != null && !dests.isEmpty()) {
            dfs(dests.poll());          // use the ticket
        }
        res.addFirst(airport);          // stuck: add it to the front
    }
}