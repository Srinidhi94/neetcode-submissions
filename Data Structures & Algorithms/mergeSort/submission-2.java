// Definition for a pair.
// class Pair {
//     public int key;
//     public String value;
//
//     public Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
class Solution {
    public List<Pair> mergeSort(List<Pair> pairs) {
        mergeSort(pairs, 0, pairs.size() - 1);
        return pairs;
    }

    private void mergeSort(List<Pair> pairs, int start, int end) {
        if (start < end) {
            int middle = start + (end - start) / 2;
            mergeSort(pairs, start, middle);
            mergeSort(pairs, middle + 1, end);
            merge(pairs, start, middle, end);
        }
    }

    private void merge(List<Pair> pairs, int start, int middle, int end) {
        int leftLength = middle - start + 1;
        int rightLength = end - middle;

        List<Pair> leftArray = new ArrayList<>(leftLength);
        List<Pair> rightArray = new ArrayList<>(rightLength);

        for (int i = 0; i < leftLength; i++) {
            leftArray.add(pairs.get(start + i));
        }

        for (int i = 0; i < rightLength; i++) {
            rightArray.add(pairs.get(middle + i + 1));
        }

        int leftIndex = 0;
        int rightIndex = 0;
        int mergeIndex = start;

        while (leftIndex < leftLength && rightIndex < rightLength) {
            if (leftArray.get(leftIndex).key <= rightArray.get(rightIndex).key) {
                pairs.set(mergeIndex, leftArray.get(leftIndex));
                leftIndex++;
            } else {
                pairs.set(mergeIndex, rightArray.get(rightIndex));
                rightIndex++;
            }
            mergeIndex++;
        }

        while (leftIndex < leftLength) {
            pairs.set(mergeIndex, leftArray.get(leftIndex));
            leftIndex++;
            mergeIndex++;
        }

        while (rightIndex < rightLength) {
            pairs.set(mergeIndex, rightArray.get(rightIndex));
            rightIndex++;
            mergeIndex++;
        }
    }
}
