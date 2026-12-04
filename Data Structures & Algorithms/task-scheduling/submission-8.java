class Solution {

    public int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        for (int i = 0; i < tasks.length; i++) {
            count[tasks[i] - 'A']++;
        }

        int maxFreq = 0;
        int maxFreqIndex = -1;
        for (int i = 0; i < count.length; i++) {
            if (count[i] > maxFreq) {
                maxFreq = count[i];
                maxFreqIndex = i;
            }
        }

        int idle = (maxFreq - 1) * n;
        for (int i = 0; i < count.length; i++) {
            if (i == maxFreqIndex) {
                continue;
            }
            idle -= Math.min(maxFreq - 1, count[i]);
        }

        return tasks.length + Math.max(0, idle);
    }
}
