class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> countMap = new HashMap<>();
        List<List<Integer>> temp = new ArrayList<>(nums.length + 1);
        List<Integer> result = new ArrayList<>();

        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        for (int i = 0; i <= nums.length; i++) {
            temp.add(new ArrayList<>());
        }

        countMap.forEach((num, freq) -> { temp.get(freq).add(num); });

        int count = 0;
        for (int j = temp.size() - 1; j > 0 && count < k; j--) {
            for (int num : temp.get(j)) {
                result.add(num);
                count++;
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
