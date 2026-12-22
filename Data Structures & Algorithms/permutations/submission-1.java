class Solution {

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());
        for (int i = 0; i < nums.length; i++) {
            List<List<Integer>> newResult = new ArrayList<>();
            for (List<Integer> perm : result) {
                for (int j = 0; j <= perm.size(); j++) {
                    List<Integer> copy = new ArrayList<>(perm);
                    copy.add(j, nums[i]);
                    newResult.add(copy);
                }
            }
            result = newResult;
        }
        return result;
    }
}
