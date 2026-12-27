class TimeMap {
    private HashMap<String, List<Pair>> map;

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new Pair<>(value, timestamp));
    }

    public String get(String key, int timestamp) {
        String res = "";

        List<Pair> values = map.getOrDefault(key, new ArrayList<>());

        int l = 0;
        int r = values.size() - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;

            Pair<String, Integer> pair = values.get(mid);
            if (pair.value <= timestamp) {
                res = pair.key;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        return res;
    }
}

private static class Pair<String, Integer> {
    String key;
    Integer value;

    Pair(String k, Integer v) {
        key = k;
        value = v;
    }
}
