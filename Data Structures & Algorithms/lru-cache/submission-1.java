class LRUCache {
    private class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.prev = null;
            this.next = null;
        }
    }

    HashMap<Integer, Node> cache;
    int capacity;
    
    Node least;
    Node most;
    int size;

    public LRUCache(int capacity) {
        cache = new HashMap<>();
        this.capacity = capacity;

        least = new Node(Integer.MIN_VALUE, Integer.MIN_VALUE);
        most = new Node(Integer.MAX_VALUE, Integer.MAX_VALUE);
        least.next = most;
        most.prev = least;
        size = 0;
    }
    
    public int get(int key) {
        int result = -1;
        if (cache.containsKey(key)) {
            Node temp = cache.get(key);
            result = temp.value;
            remove(temp);
            insert(temp);
        }

        return result;
    }
    
    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            remove(cache.get(key));
        }

        Node newNode = new Node(key, value);
        cache.put(key, newNode);
        insert(newNode);

        if (cache.size() > capacity) {
            Node lru = least.next;
            remove(lru);
            cache.remove(lru.key);
        }
    }

    private void remove(Node node) {
        Node prev = node.prev;
        Node nxt = node.next;

        prev.next = nxt;
        nxt.prev = prev;
        node.prev = null;
        node.next = null;
    }

    private void insert(Node node) {
        Node nxt = most;
        Node prev = most.prev;

        prev.next = nxt.prev = node;
        node.next = nxt;
        node.prev = prev;
    }
}
