class Solution {

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        int[] currentSum = new int[1];
        generate(nums, 0, target, current, currentSum, result);
        return result;
    }

    private void generate(
        int[] nums,
        int index,
        int target,
        List<Integer> current,
        int[] currentSum,
        List<List<Integer>> result
    ) {
        if (index == nums.length || currentSum[0] > target) {
            return;
        }
        if (currentSum[0] == target) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = index; i < nums.length; i++) {
            current.add(nums[i]);
            currentSum[0] += nums[i];

            generate(nums, i, target, current, currentSum, result);

            current.remove(current.size() - 1);
            currentSum[0] -= nums[i];
        }
    }
}
