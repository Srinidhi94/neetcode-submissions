class TimeMap {
    private static class Pair<Integer, String> {
        Integer key;
        String value;

        Pair(Integer k, String v) {
            key = k;
            value = v;
        }
    }

    private HashMap<String, List<Pair>> map;

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new Pair<>(timestamp, value));
    }

    public String get(String key, int timestamp) {
        String res = "";

        List<Pair> values = map.getOrDefault(key, new ArrayList<>());

        int l = 0;
        int r = values.size() - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;

            Pair<Integer, String> pair = values.get(mid);
            if (pair.key <= timestamp) {
                res = pair.value;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        return res;
    }
}
