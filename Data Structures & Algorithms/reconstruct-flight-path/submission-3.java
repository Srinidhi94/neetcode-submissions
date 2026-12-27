class Solution {
    private final HashMap<String, PriorityQueue<String>> adj = new HashMap<>();
    private final List<String> result = new ArrayList<>();
    
    public List<String> findItinerary(List<List<String>> tickets) {
        for (List<String> ticket : tickets) {
            adj.putIfAbsent(ticket.get(0), new PriorityQueue<>());
            adj.get(ticket.get(0)).offer(ticket.get(1));
        }

        buildItinerary("JFK");
        Collections.reverse(result);
        return result;
    }

    private void buildItinerary(String src) {
        PriorityQueue<String> destinations = adj.get(src);
        while (destinations != null && !destinations.isEmpty()) {
            String dest = destinations.poll();
            buildItinerary(dest);
        }

        result.add(src);
    }
}
