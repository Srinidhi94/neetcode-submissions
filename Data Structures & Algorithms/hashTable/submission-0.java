class Node {
    int key;
    int value;
    Node next;

    Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

class HashTable {
    int capacity;
    int size;
    Node[] table;

    public HashTable(int capacity) {
        this.capacity = capacity;
        size = 0;
        table = new Node[this.capacity];
    }

    private int hashFunction(int key) {
        return key % capacity;
    }

    public void insert(int key, int value) {
        int index = hashFunction(key);
        Node node = table[index];

        if (node == null) {
            table[index] = new Node(key, value);
            size++;
        } else {
            Node prev = null;
            while (node != null) {
                if (node.key == key) {
                    node.value = value;
                    return;
                }
                prev = node;
                node = node.next;
            }
            prev.next = new Node(key, value);
            size++;
        }

        if ((double) size / capacity >= 0.5) {
            resize();
        }
    }

    public int get(int key) {
        int index = hashFunction(key);
        Node node = table[index];

        while (node != null) {
            if (node.key == key) {
                return node.value;
            }
            node = node.next;
        }

        return -1;
    }

    public boolean remove(int key) {
        int index = hashFunction(key);
        Node node = table[index];
        Node prev = null;

        while (node != null) {
            if (node.key == key) {
                if (prev != null) {
                    prev.next = node.next;
                } else {
                    this.table[index] = node.next;
                }

                this.size--;
                return true;
            }

            prev = node;
            node = node.next;
        }

        return false;
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }

    public void resize() {
        int newCapacity = capacity * 2;
        Node[] newTable = new Node[newCapacity];

        for (Node node : table) {
            while (node != null) {
                int index = node.key % newCapacity;

                if (newTable[index] == null) {
                    newTable[index] = new Node(node.key, node.value);
                } else {
                    Node newNode = newTable[index];
                    while (newNode.next != null) {
                        newNode = newNode.next;
                    }
                    newNode.next = new Node(node.key, node.value);
                }

                node = node.next;
            }
        }

        this.capacity = newCapacity;
        this.table = newTable;
    }
}
