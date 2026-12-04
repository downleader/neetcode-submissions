class Solution {

    public int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        for (int i = 0; i < tasks.length; i++) {
            count[tasks[i] - 'A']++;
        }

        int maxFreq = 0;
        for (int i = 0; i < count.length; i++) {
            maxFreq = Math.max(maxFreq, count[i]);
        }

        int maxFreqCount = 0;
        for (int i = 0; i < count.length; i++) {
            if (count[i] == maxFreq) {
                maxFreqCount++;
            }
        }

        int time = (maxFreq - 1) * (n + 1) + maxFreqCount;
        return Math.max(time, tasks.length);
    }
}
