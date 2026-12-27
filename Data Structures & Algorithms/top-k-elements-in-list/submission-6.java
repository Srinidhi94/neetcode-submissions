class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<Integer>[] freqArray = new List[nums.length + 1];
        for (int i = 0; i < freqArray.length; i++) {
            freqArray[i] = new ArrayList<>();
        }

        map.forEach((elem, freq) -> {
            freqArray[freq].add(elem); 
        });

        List<Integer> result = new ArrayList<>();
        for (int j = freqArray.length - 1; j >= 0 && result.size() < k; j--) {
            for (int elem : freqArray[j]) {
                result.add(elem);
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
