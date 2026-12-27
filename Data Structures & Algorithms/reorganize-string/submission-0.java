class Solution {
    public String reorganizeString(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (Character c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Pair> maxHeap = new PriorityQueue<>((a, b) -> b.freq - a.freq);
        map.forEach((c, f) -> {
            maxHeap.offer(new Pair(c, f));
        });


        StringBuilder builder = new StringBuilder();
        Pair prev = null;
        while (!maxHeap.isEmpty()) {
            Pair curr = maxHeap.poll();
            builder.append(curr.c);
            curr.freq--;

            if (prev != null && prev.freq > 0) maxHeap.offer(prev);
            prev = curr;
        }

        return builder.length() == s.length() ? builder.toString() : "";
    }

    private class Pair {
        char c;
        int freq;

        Pair (char c, int freq) {
            this.c = c;
            this.freq = freq;
        }
    }
}