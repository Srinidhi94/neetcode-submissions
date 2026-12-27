class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        List<Integer>[] freqArray = new List[nums.length + 1];
        for (int i = 0; i < freqArray.length; i++) {
            freqArray[i] = new ArrayList<>();
        }

        map.forEach((num, freq) -> { freqArray[freq].add(num); });

        List<Integer> result = new ArrayList<>();
        for (int j = freqArray.length - 1; j >= 0 && result.size() < k; j--) {
            for (int elem : freqArray[j]) {
                result.add(elem);
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
