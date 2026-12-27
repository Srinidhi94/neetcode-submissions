class Deque {
    class Node {
        int value;
        Node next;
        Node prev;

        public Node(int value) {
            this.value = value;
            next = null;
            prev = null;
        }
    }

    Node head;

    public Deque() {}

    public boolean isEmpty() {
        return head == null;
    }

    public void append(int value) {
        Node newNode = new Node(value);

        if (isEmpty()) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public void appendleft(int value) {
        Node newNode = new Node(value);

        if (isEmpty()) {
            head = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }

    public int pop() {
        int output = -1;

        if (isEmpty())
            return output;

        if (head.next == null) {
            output = head.value;
            head = head.next;
            return output;
        }

        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }

        output = temp.next.value;
        temp.next = null;
        return output;
    }

    public int popleft() {
        int output = -1;
        if (isEmpty())
            return output;

        output = head.value;
        head = head.next;
        return output;
    }
}
