class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // 1 : 2
        // 2 : 2
        // 3 : 3
        // 1000000 : 1

        // freq : [0,    1,    2,     3,   4, ...., nums.length]
        // elem : [[0], [0], [1, 2], [3], [0], ...., nums.length]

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
        for (int i = freqArray.length - 1; i >= 0 && result.size() < k; i--) {
            for (int elem : freqArray[i]) {
                result.add(elem);
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
