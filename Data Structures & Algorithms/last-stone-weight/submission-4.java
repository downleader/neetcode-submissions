class Solution {

    public int lastStoneWeight(int[] stones) {
        int maxWeight = 0;
        for (int i = 0; i < stones.length; i++) {
            maxWeight = Math.max(maxWeight, stones[i]);
        }

        int[] buckets = new int[maxWeight + 1];
        for (int i = 0; i < stones.length; i++) {
            buckets[stones[i]]++;
        }

        int leftoverWeight = 0;
        for (int i = buckets.length - 1; i >= 0; i--) {
            if (buckets[i] % 2 != 0) {
                int j = i - 1;
                while (j >= 0 && buckets[j] == 0) {
                    j--;
                }
                if (j >= 0) {
                    buckets[i - j]++;
                    buckets[i]--;
                    buckets[j]--;
                } else {
                    leftoverWeight = i;
                }
            } else {
                buckets[i] = 0;
            }
        }

        return leftoverWeight;
    }
}
