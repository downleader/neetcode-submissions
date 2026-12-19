class Solution {

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        generate(nums, 0, target, current, 0, result);
        return result;
    }

    private void generate(
        int[] nums,
        int index,
        int target,
        List<Integer> current,
        int currentSum,
        List<List<Integer>> result
    ) {
        if (index == nums.length || currentSum > target) {
            return;
        }
        if (currentSum == target) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = index; i < nums.length; i++) {
            current.add(nums[i]);
            generate(nums, i, target, current, currentSum + nums[i], result);
            current.remove(current.size() - 1);
        }
    }
}
