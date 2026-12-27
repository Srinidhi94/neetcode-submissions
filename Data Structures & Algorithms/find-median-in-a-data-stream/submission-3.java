class MedianFinder {
    PriorityQueue<Integer> smallHeap;
    PriorityQueue<Integer> largeHeap;
    private boolean even = true;

    public MedianFinder() {
        smallHeap = new PriorityQueue<>(Collections.reverseOrder());
        largeHeap = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        if (even) {
            largeHeap.offer(num);
            smallHeap.offer(largeHeap.poll());
        } else {
            smallHeap.offer(num);
            largeHeap.offer(smallHeap.poll());
        }
        even = !even;
    }
    
    public double findMedian() {
        if (even) {
            return (smallHeap.peek() + largeHeap.peek()) / 2.0;
        } else {
            return smallHeap.peek();
        }
    }
}
