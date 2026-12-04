class Solution {

    public int leastInterval(char[] tasks, int n) {
        int[] counts = new int[26];
        for (int i = 0; i < tasks.length; i++) {
            counts[tasks[i] - 'A']++;
        }

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b.compareTo(a));
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] != 0) {
                maxHeap.add(counts[i]);
            }
        }

        Queue<int[]> queue = new LinkedList<>();

        int time = 0;
        while (!maxHeap.isEmpty() || !queue.isEmpty()) {
            if (!maxHeap.isEmpty()) {
                time++;
                Integer top = maxHeap.remove();
                if (--top > 0) {
                    queue.add(new int[] { top, time + n });
                }
            } else {
                int[] next = queue.peek();
                time = next[1];
            }
            if (!queue.isEmpty() && queue.peek()[1] == time) {
                maxHeap.add(queue.remove()[0]);
            }
        }

        return time;
    }
}
