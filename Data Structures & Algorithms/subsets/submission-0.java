class Solution {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());

        List<Integer> subset = new ArrayList<>();
        generate(nums, 0, subset, result);

        return result;
    }

    private void generate(
        int[] nums,
        int index,
        List<Integer> current,
        List<List<Integer>> result
    ) {
        if (index == nums.length) {
            return;
        }
        for (int i = index; i < nums.length; i++) {
            current.add(nums[i]);
            result.add(new ArrayList<>(current));
            generate(nums, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }
}
