class Solution {
    public List<Pair> mergeSort(List<Pair> pairs) {
        mergeSort(pairs, 0, pairs.size() - 1);
        return pairs;
    }

    private void mergeSort(List<Pair> pairs, int start, int end) {
        if (start >= end) return;                  // 0 or 1 element: already sorted

        int middle = start + (end - start) / 2;
        mergeSort(pairs, start, middle);
        mergeSort(pairs, middle + 1, end);
        merge(pairs, start, middle, end);
    }

    private void merge(List<Pair> pairs, int start, int middle, int end) {
        // subList(from, to) excludes 'to', so +1 to include middle and end
        List<Pair> leftHalf = new ArrayList<>(pairs.subList(start, middle + 1));
        List<Pair> rightHalf = new ArrayList<>(pairs.subList(middle + 1, end + 1));

        int leftIndex = 0;
        int rightIndex = 0;
        int mergeIndex = start;

        while (leftIndex < leftHalf.size() && rightIndex < rightHalf.size()) {
            if (leftHalf.get(leftIndex).key <= rightHalf.get(rightIndex).key) {
                pairs.set(mergeIndex, leftHalf.get(leftIndex));
                leftIndex++;
            } else {
                pairs.set(mergeIndex, rightHalf.get(rightIndex));
                rightIndex++;
            }
            mergeIndex++;
        }

        while (leftIndex < leftHalf.size()) {
            pairs.set(mergeIndex, leftHalf.get(leftIndex));
            leftIndex++;
            mergeIndex++;
        }

        while (rightIndex < rightHalf.size()) {
            pairs.set(mergeIndex, rightHalf.get(rightIndex));
            rightIndex++;
            mergeIndex++;
        }
    }
}