class MinStack {
    Stack<Integer> minStack;
    Stack<Integer> tempStack;

    public MinStack() {
        this.minStack = new Stack<>();
        this.tempStack = new Stack<>();
    }
    
    public void push(int val) {
        minStack.push(val);
        if (tempStack.isEmpty() || tempStack.peek() >= val) {
            tempStack.push(val);
        }
    }
    
    public void pop() {
        int tempVal = minStack.pop();
        if (!tempStack.isEmpty() && tempStack.peek() == tempVal) {
            tempStack.pop();
        }
    }
    
    public int top() {
        return minStack.peek();
    }
    
    public int getMin() {
        return tempStack.peek();
    }
}
