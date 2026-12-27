class LFUCache {
    private class ListNode {
        int key, value, freq;
        ListNode prev, next;

        ListNode(int key, int value) {
            this.key = key;
            this.value = value;
            this.freq = 1;
        }
    }

    private class DoublyLinkedList {
        private ListNode left, right;
        private int size;

        DoublyLinkedList() {
            this.left = new ListNode(0, 0);
            this.right = new ListNode(0, 0);
            
            left.next = right;
            right.prev = left;
            size = 0;
        }

        public int size() {
            return size;
        }

        public void pushRight(ListNode node) {
            ListNode next = right;
            ListNode prev = right.prev;

            prev.next = next.prev = node;
            node.prev = prev;
            node.next = next;
            size++;
        }

        public void pop(ListNode node) {
            ListNode prev = node.prev;
            ListNode next = node.next;

            prev.next = next;
            next.prev = prev;
            node.prev = node.next = null;
            size--;
        }

        public ListNode popLeft() {
            ListNode node = left.next;
            pop(node);
            return node;
        }
    }

    private int capacity;
    private int lfuCount;
    private HashMap<Integer, ListNode> nodeMap;
    private HashMap<Integer, DoublyLinkedList> listMap;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        lfuCount = 0;
        nodeMap = new HashMap<>();
        listMap = new HashMap<>();
    }

    private void counter(ListNode node) {
        int count = node.freq;
        listMap.get(count).pop(node);

        if (count == lfuCount && listMap.get(count).size() == 0) {
            lfuCount++;
        }

        node.freq++;
        listMap.putIfAbsent(node.freq, new DoublyLinkedList());
        listMap.get(node.freq).pushRight(node);
    }
    
    public int get(int key) {
        if (!nodeMap.containsKey(key)) {
            return -1;
        }

        ListNode node = nodeMap.get(key);
        counter(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }

        if (nodeMap.containsKey(key)) {
            ListNode node = nodeMap.get(key);
            node.value = value;
            counter(node);
            return;
        }

        if (nodeMap.size() == capacity) {
            ListNode toRemove = listMap.get(lfuCount).popLeft();
            nodeMap.remove(toRemove.key);
        }

        ListNode node = new ListNode(key, value);
        nodeMap.put(key, node);
        listMap.putIfAbsent(1, new DoublyLinkedList());
        listMap.get(1).pushRight(node);
        lfuCount = 1;
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */