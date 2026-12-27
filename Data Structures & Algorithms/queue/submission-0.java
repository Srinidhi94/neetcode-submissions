class Deque {
    LinkedList<Integer> queue;

    public Deque() {
        queue = new LinkedList<>();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void append(int value) {
       queue.add(value);
    }

    public void appendleft(int value) {
        queue.addFirst(value);
    }

    public int pop() {
        if (isEmpty()) return -1;

        return queue.removeLast();
    }

    public int popleft() {
        if (isEmpty()) return -1;
        
        return queue.removeFirst();
    }
}
