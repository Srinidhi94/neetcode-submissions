class MinStack {
    class Node {
        int value;
        Node next;

        public Node() {}
        public Node(int value) {
            this.value = value;
        }
    }

    Node top;
    Stack<Integer> extraStack = new Stack<>();

    public MinStack() {}
    
    public void push(int val) {
        Node newVal = new Node(val);
        newVal.next = top;
        top = newVal;

        if (extraStack.isEmpty() || extraStack.peek() >= val) {
            extraStack.push(val);
        }
    }
    
    public void pop() {
        Node temp = top;
        if (top != null) {
            top = top.next;
            temp.next = null;
        } else {
            return;
        }

        if (!extraStack.isEmpty() && extraStack.peek() == temp.value) {
            extraStack.pop();
        }
    }
    
    public int top() {
        return top.value;
    }
    
    public int getMin() {
        return extraStack.peek();
    }
}
