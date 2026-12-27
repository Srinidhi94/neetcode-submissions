class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        List<Integer>[] freqArray = new List[nums.length + 1];

        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        for (int i=0; i<freqArray.length; i++) {
            freqArray[i] = new ArrayList<>();
        }

        count.forEach((num, freq) -> {
            freqArray[freq].add(num);
        });
        
        List<Integer> result = new ArrayList<>();
        for (int j = freqArray.length - 1; j >=0 && result.size() < k; j--) {
            for (int elem : freqArray[j]) {
                result.add(elem);
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
