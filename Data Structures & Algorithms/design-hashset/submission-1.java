class MyHashSet {
    class ListNode {
        int val;
        ListNode next;

        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { 
            this.val = val;
            this.next = next;
        }
    }
    ListNode top;

    public MyHashSet() {
        top = null;
    }
    
    public void add(int key) {
        if (contains(key)) return;
        top = new ListNode(key, top);
    }
    
    public void remove(int key) {
        if (top == null) return;
        if (top.val == key) {
            top = top.next;
            return;
        }

        ListNode temp = top;
        while (temp.next != null) {
            if (temp.next.val == key) {
                temp.next = temp.next.next;
                return;
            }

            temp = temp.next;
        }
    }
    
    public boolean contains(int key) {
        ListNode temp = top;

        while (temp != null) {
            if (temp.val == key) {
                return true;
            }

            temp = temp.next;
        }

        return false;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */