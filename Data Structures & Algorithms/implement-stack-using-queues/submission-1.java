class MyStack {
    Queue<Integer> main;

    public MyStack() {
        main = new ArrayDeque<>();
    }
    
    public void push(int x) {
        Queue<Integer> temp = new ArrayDeque<>();
        temp.add(x);

        while (!main.isEmpty()) {
            temp.add(main.poll());
        }

        main = temp;
    }
    
    public int pop() {
        return main.poll();
    }
    
    public int top() {
        return main.peek();
    }
    
    public boolean empty() {
        return main.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */