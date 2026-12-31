class MedianFinder {
    PriorityQueue<Integer> largeHalf = new PriorityQueue<>();
    PriorityQueue<Integer> smallHalf = new PriorityQueue<>(Comparator.reverseOrder());
    public MedianFinder() {}
    
    public void addNum(int num) {
        smallHalf.offer(num);
        largeHalf.offer(smallHalf.poll());
        if(largeHalf.size() > smallHalf.size()) smallHalf.offer(largeHalf.poll());
    }
    
    public double findMedian() {
        if(smallHalf.size() == largeHalf.size())
            return ((double) smallHalf.peek() + largeHalf.peek()) / 2;
        return smallHalf.peek();
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */