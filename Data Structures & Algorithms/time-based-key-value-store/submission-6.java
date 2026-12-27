class TimeMap {
    HashMap<String, List<Pair>> store;

    public TimeMap() {
        store = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        store.putIfAbsent(key, new ArrayList<>());
        store.get(key).add(new Pair(value, timestamp));
    }
    
    public String get(String key, int timestamp) {
        String result = "";

        if (!store.containsKey(key)) {
            return result;
        }

        List<Pair> values = store.get(key);
        int l = 0;
        int r = values.size() - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;

            Pair entry = values.get(mid);
            int prev = entry.timestamp;
            if (prev <= timestamp) {
                result = entry.value;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        return result;
    }
}

class Pair {
    String value;
    int timestamp;

    Pair(String value, int timestamp) {
        this.value = value;
        this.timestamp = timestamp;
    }
}
