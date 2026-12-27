class LRUCache {
    private class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node() {}

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    Node dummyHead;
    Node dummyTail;
    HashMap<Integer, Node> cache;
    int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();

        dummyHead = new Node();
        dummyTail = new Node();
        dummyHead.next = dummyTail;
        dummyTail.prev = dummyHead;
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
        insert(newNode);
        cache.put(key, newNode);

        if (cache.size() > capacity) {
            Node lru = dummyHead.next;
            remove(lru);
            cache.remove(lru.key);
        }
    }

    private void insert(Node node) {
        Node prev = dummyTail.prev;
        Node nxt = dummyTail;

        prev.next = nxt.prev = node;
        node.next = nxt;
        node.prev = prev;
    }

    private void remove(Node node) {
        Node prev = node.prev;
        Node nxt = node.next;

        prev.next = nxt;
        nxt.prev = prev;

        node.next = node.prev = null;
    }
}
