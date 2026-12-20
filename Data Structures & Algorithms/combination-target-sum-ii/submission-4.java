class Solution {

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Set<List<Integer>> result = new HashSet<>();
        List<Integer> current = new ArrayList<>();
        Arrays.sort(candidates);
        generate(candidates, 0, target, 0, current, result);
        return new ArrayList<>(result);
    }

    private void generate(
        int[] candidates,
        int index,
        int target,
        int currentSum,
        List<Integer> current,
        Set<List<Integer>> result
    ) {
        if (currentSum == target) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (index == candidates.length || currentSum > target) {
            return;
        }
        current.add(candidates[index]);
        generate(candidates, index + 1, target, currentSum + candidates[index], current, result);
        current.remove(current.size() - 1);

        int start = index;
        do {
            index++;
        } while (index < candidates.length && candidates[index] == candidates[start]);
        generate(candidates, index, target, currentSum, current, result);
    }
}
