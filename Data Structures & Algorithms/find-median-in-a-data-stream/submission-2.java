class MedianFinder {

    private final PriorityQueue<Integer> maxHeap;
    private final PriorityQueue<Integer> minHeap;

    public MedianFinder() {
        this.maxHeap = new PriorityQueue<>((a, b) -> b.compareTo(a));
        this.minHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if (!minHeap.isEmpty() && num > minHeap.peek()) {
            minHeap.add(num);
        } else {
            maxHeap.add(num);
        }
        if (maxHeap.size() - minHeap.size() > 1) {
            minHeap.add(maxHeap.remove());
        } else if (minHeap.size() - maxHeap.size() > 1) {
            maxHeap.add(minHeap.remove());
        }
    }

    public double findMedian() {
         if (maxHeap.isEmpty() && minHeap.isEmpty()) {
            throw new IllegalStateException("No elements present.");
         }
         if (maxHeap.size() > minHeap.size()) {
            return maxHeap.peek();
         } else if (minHeap.size() > maxHeap.size()) {
            return minHeap.peek();
         } else {
            return (maxHeap.peek() + minHeap.peek()) / 2.0;
         }
    }
}
