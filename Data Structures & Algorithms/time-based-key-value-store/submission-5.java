class TimeMap {
    HashMap<String, List<Entry>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new Entry<>(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        String result = "";
        if (!map.containsKey(key)) return result;

        List<Entry> values = map.get(key);
        int l = 0;
        int r = values.size() - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;
            Entry<Integer, String> entry = values.get(mid);
            int timestamp_prev = entry.timestamp;
            if (timestamp_prev <= timestamp) {
                result = entry.value;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        return result;
    }
}

class Entry<K, V> {
    K timestamp;
    V value;

    Entry(K timestamp, V value) {
        this.timestamp = timestamp;
        this.value = value;
    }
}
