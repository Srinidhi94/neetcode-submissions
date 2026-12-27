class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        List<List<Integer>> freqArray = new ArrayList<>(nums.length + 1);
        List<Integer> res = new ArrayList<>(k);

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int i=0; i<=nums.length; i++) {
            freqArray.add(new ArrayList<>());
        }

        map.forEach((num, freq) -> {
           freqArray.get(freq).add(num);
        });

        for (int i=freqArray.size() - 1; i>=0 && res.size() < k; i--) {
            for (Integer num : freqArray.get(i)) {
                res.add(num);
            }
        }

        return res.stream().mapToInt(Integer::intValue).toArray();
    }
}
