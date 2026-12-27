class TimeMap {
    private static class Entry {
        final int timestamp;
        final String value;

        Entry(int timestamp, String value) {
            this.timestamp = timestamp;
            this.value = value;
        }
    }

    private final Map<String, List<Entry>> history = new HashMap<>();

    public void set(String key, String value, int timestamp) {
        history.computeIfAbsent(key, k -> new ArrayList<>()).add(new Entry(timestamp, value));
    }

    public String get(String key, int timestamp) {
        List<Entry> entries = history.get(key);
        if (entries == null) return "";

        String result = "";
        int left = 0;
        int right = entries.size() - 1;

        while (left <= right) {
            int middle = left + (right - left) / 2;
            Entry entry = entries.get(middle);

            if (entry.timestamp <= timestamp) {
                result = entry.value;
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return result;
    }
}