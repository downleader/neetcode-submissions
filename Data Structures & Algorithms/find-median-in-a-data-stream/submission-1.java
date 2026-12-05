class MedianFinder {

    private final PriorityQueue<Integer> maxHeap;
    private final PriorityQueue<Integer> minHeap;

    public MedianFinder() {
        this.maxHeap = new PriorityQueue<>((a, b) -> b.compareTo(a));
        this.minHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {
        if (maxHeap.isEmpty() && minHeap.isEmpty()) {
            maxHeap.add(num);
            return;
        }
        if (maxHeap.isEmpty()) {
            int min = minHeap.peek();
            if (num < min) {
                maxHeap.add(num);
            } else {
                minHeap.add(num);
            }
        } else {
            int max = maxHeap.peek();
            if (num > max) {
                minHeap.add(num);
            } else {
                maxHeap.add(num);
            }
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
         if (maxHeap.isEmpty()) {
            return minHeap.peek();
         }
         if (minHeap.isEmpty()) {
            return maxHeap.peek();
         }
         if ((maxHeap.size() + minHeap.size()) % 2 == 0) {
            return (maxHeap.peek() + minHeap.peek()) / 2.0;
         } else {
            if (maxHeap.size() > minHeap.size()) {
                return maxHeap.peek();
            } else {
                return minHeap.peek();
            }
         }
    }
}
