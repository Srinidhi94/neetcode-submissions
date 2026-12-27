class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // 1 : 1
        // 2 : 2
        // 3 : 3

        // [0  1  2  3  4  5  6]
        // 

        List<Integer>[] temp = new List[nums.length + 1];
        for (int i = 0; i < temp.length; i++) {
            temp[i] = new ArrayList<>();
        }

        map.forEach((elem, freq) -> {
           temp[freq].add(elem); 
        });

        
        List<Integer> result = new ArrayList<>();
        for (int j = temp.length - 1; j >=0 && result.size() < k; j--) {
            for (int elem : temp[j]) {
                result.add(elem);
            }
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
