class Solution {

    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b.compareTo(a));
        for (int i = 0; i < stones.length; i++) {
            maxHeap.add(stones[i]);
        }
        while (!maxHeap.isEmpty()) {
            if (maxHeap.size() == 1) {
                return maxHeap.peek();
            }
            int first = maxHeap.remove();
            int second = maxHeap.remove();
            int diff = first - second;
            if (diff > 0) {
                maxHeap.add(diff);
            }
        }
        return 0;
    }
}
