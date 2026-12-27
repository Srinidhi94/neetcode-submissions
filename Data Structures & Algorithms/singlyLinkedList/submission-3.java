class LinkedList {
    class ListNode {
        int val;
        ListNode next;

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode() {}
    }

    ListNode head;
    int length;

    public LinkedList() {
        this.head = new ListNode();
        length = 0;
    }

    public int get(int index) {
        if (index < 0 || index >= length) {
            return -1;
        }

        if (length == 0) {
            return -1;
        }

        ListNode temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }

        return temp.val;
    }

    public void insertHead(int val) {
        ListNode temp = new ListNode(val);

        if (length == 0) {
            head = temp;
        } else {
            temp.next = head;
            head = temp;
        }

        length++;
    }

    public void insertTail(int val) {
        ListNode temp = new ListNode(val);

        if (length == 0) {
            head = temp;
        } else {
            ListNode curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = temp;
        }

        length++;
    }

    public boolean remove(int index) {
        if (index < 0 || index >= length) {
            return false;
        }

        if (index == 0) {
            head = head.next;
            length--;
            return true;
        }

        ListNode curr = head;
        for (int i = 0; i < index - 1; i++) {
            curr = curr.next;
        }
        curr.next = curr.next.next;
        length--;
        return true;
    }

    public ArrayList<Integer> getValues() {
        if (length == 0) {
            return new ArrayList<>();
        }

        ListNode temp = head;
        ArrayList<Integer> output = new ArrayList<>();

        while (temp != null) {
            output.add(temp.val);
            temp = temp.next;
        }

        return output;
    }
}
