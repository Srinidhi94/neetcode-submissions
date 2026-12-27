class Solution {
    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);

        checkCombination(candidates, 0, new ArrayList<>(), 0, target);
        return result;
    }

    private void checkCombination(int[] candidates, int start, List<Integer> curr, int total, int target) {
        if (total == target) {
            result.add(new ArrayList<>(curr));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            if (total + candidates[i] > target) {
                break;
            }

            curr.add(candidates[i]);
            checkCombination(candidates, i + 1, curr, total + candidates[i], target);
            curr.remove(curr.size() - 1);
        }
    }
}
