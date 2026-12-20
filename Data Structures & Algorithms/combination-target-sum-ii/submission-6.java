class Solution {

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        Arrays.sort(candidates);
        generate(candidates, 0, target, 0, current, result);
        return result;
    }

    private void generate(
        int[] candidates,
        int index,
        int target,
        int currentSum,
        List<Integer> current,
        List<List<Integer>> result
    ) {
        if (currentSum == target) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (index == candidates.length || currentSum > target) {
            return;
        }

        if (currentSum + candidates[index] > target) {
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
