class Solution {

    public int leastInterval(char[] tasks, int n) {
        if (n <= 0) {
            return tasks.length;
        }

        int maxFrequency = 0;
        int maxFreqCount = 0;

        char[] frequencies = new char[26];
        for (char t : tasks) {
            int index = t - 'A';
            frequencies[index]++;
            maxFrequency = Math.max(maxFrequency, frequencies[index]);
        }
        for (int i = 0; i < frequencies.length; i++) {
            if (frequencies[i] == maxFrequency) {
                maxFreqCount++;
            }
        }

        int time = (maxFrequency - 1) * (n + 1) + maxFreqCount;
        return Math.max(tasks.length, time);
    }
}
