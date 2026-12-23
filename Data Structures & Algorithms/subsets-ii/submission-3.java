class Solution {

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());

        Arrays.sort(nums);

        int prevIndex = 0;
        for (int i = 0; i < nums.length; i++) {
            int index = (i > 0) && (nums[i - 1] == nums[i]) ? prevIndex : 0;
            List<List<Integer>> newSubsets = new ArrayList<>();
            for (int j = index; j < result.size(); j++) {
                List<Integer> subset = new ArrayList<>(result.get(j));
                subset.add(nums[i]);
                newSubsets.add(subset);
            }
            prevIndex = result.size();
            result.addAll(newSubsets);
        }

        return result;
    }
}
