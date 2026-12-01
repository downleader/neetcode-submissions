class Solution {

    public int[][] kClosest(int[][] points, int k) {
        int l = 0;
        int r = points.length - 1;

        while (l <= r) {
            int pivotIndex = l + (r - l) / 2;
            int position = partition(points, l, r, pivotIndex);
            if (position == k - 1) {
                break;
            } else if (position < k - 1) {
                l = position + 1;
            } else {
                r = position;
            }
        }

        return Arrays.copyOf(points, k);
    }

    private int partition(int[][] points, int l, int r, int pivotIndex) {
        long pivot = getDistance(points[pivotIndex]);

        int i = l - 1;
        int j = r + 1;

        while (true) {
            do {
                i++;
            } while (getDistance(points[i]) < pivot);
            do {
                j--;
            } while (getDistance(points[j]) > pivot);

            if (i >= j) {
                return j;
            }

            int[] temp = points[i];
            points[i] = points[j];
            points[j] = temp;
        }
    }

    private long getDistance(int[] point) {
        return ((long) point[0] * point[0]) + ((long) point[1] * point[1]);
    }
}
