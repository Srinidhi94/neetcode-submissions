class MinStack {
    ListNode head;
    ListNode minHead;

    public MinStack() {
        head = null;
        minHead = null;
    }
    
    public void push(int val) {
        ListNode newNode = new ListNode(val);
        newNode.next = head;
        head = newNode;

        if (minHead == null || newNode.val <= minHead.val) {
            ListNode minNode = new ListNode(val);
            minNode.next = minHead;
            minHead = minNode;
        }
    }
    
    public void pop() {
        if (head == null) return;
        ListNode temp = head;
        head = head.next;

        if (minHead != null && minHead.val == temp.val) {
            minHead = minHead.next;
        }
    }
    
    public int top() {
        if (head == null) return -1;

        return head.val;
    }
    
    public int getMin() {
        if (minHead == null) return -1;

        return minHead.val;
    }
}

class ListNode {
    int val;
    ListNode next;

    ListNode() {}
    ListNode(int value) {
        val = value;
    } 
}
