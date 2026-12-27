// Definition for a pair.
// class Pair {
//     int key;
//     String value;
//
//     public Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
class Solution {
    public List<Pair> quickSort(List<Pair> pairs) {
        return quickSort(pairs, 0, pairs.size() - 1);
    }

    private List<Pair> quickSort(List<Pair> pairs, int start, int end) {
        if (start < end) {
            int pivot = partition(pairs, start, end);

            quickSort(pairs, start, pivot - 1);
            quickSort(pairs, pivot + 1, end);
        }

        return pairs;
    }

    private int partition(List<Pair> pairs, int start, int end) {
        int pivot = pairs.get(end).key;

        int i = start - 1;
        for (int j = start; j < pairs.size(); j++) {
            if (pairs.get(j).key < pivot) {
                i++;
                Pair temp = pairs.get(j);
                pairs.set(j, pairs.get(i));
                pairs.set(i, temp);
            }
        }

        i++;
        Pair temp = pairs.get(end);
        pairs.set(end, pairs.get(i));
        pairs.set(i, temp);

        return i;
    }
}
