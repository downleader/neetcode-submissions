class Solution {

    public int findKthLargest(int[] nums, int k) {
        int n = nums.length;
        int l = 0;
        int r = n - 1;

        while (l < r) {
            int pivotIndex = l + (r - l) / 2;
            int mid = partition(nums, l, r, pivotIndex);
            if (mid < n - k) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }

        return nums[n - k];
    }

    private int partition(int[] nums, int l, int r, int pivotIndex) {
        long pivot = nums[pivotIndex];

        int i = l - 1;
        int j = r + 1;

        while (true) {
            do {
                i++;
            } while (nums[i] < pivot);
            do {
                j--;
            } while (nums[j] > pivot);

            if (i >= j) {
                break;
            }

            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }

        return j;
    }
}
