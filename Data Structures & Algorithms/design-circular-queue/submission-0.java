class ListNode {
    int val;
    ListNode prev;
    ListNode next;

    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode prev, ListNode next) {
        this.val = val;
        this.prev = prev;
        this.next = next;
    }
}

class MyCircularQueue {
    ListNode dummyHead;
    ListNode dummyTail;
    int maxSize;
    int currSize;

    public MyCircularQueue(int k) {
        this.maxSize = k;

        dummyHead = new ListNode(0);
        dummyTail = new ListNode(0);
        dummyHead.next = dummyTail;
        dummyTail.prev = dummyHead;
    }
    
    public boolean enQueue(int value) {
        if (isFull()) return false;

        ListNode newNode = new ListNode(value);
        newNode.next = dummyTail;
        dummyTail.prev.next = newNode;
        newNode.prev = dummyTail.prev;
        dummyTail.prev = newNode;
        
        currSize++;
        return true;
    }
    
    public boolean deQueue() {
        if (isEmpty()) return false;

        ListNode temp = dummyHead.next;
        dummyHead.next = temp.next;
        temp.next.prev = dummyHead;
        temp.prev = temp.next = null;

        currSize--;
        return true;
    }
    
    public int Front() {
        return isEmpty() ? -1 : dummyHead.next.val;
    }
    
    public int Rear() {
        return isEmpty() ? -1 : dummyTail.prev.val;
    }
    
    public boolean isEmpty() {
        return currSize == 0;
    }
    
    public boolean isFull() {
        return currSize == maxSize;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */