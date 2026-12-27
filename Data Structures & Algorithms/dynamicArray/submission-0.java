class DynamicArray {
    int[] array;
    int currSize;
    int capacity;

    public DynamicArray(int capacity) {
        array = new int[capacity];
        currSize = 0;
        this.capacity = capacity;
    }

    public int get(int i) {
        return array[i];
    }

    public void set(int i, int n) {
        array[i] = n;
    }

    public void pushback(int n) {
        if (currSize == array.length) {
            resize();
        }

        array[currSize] = n;
        currSize++;
    }

    public int popback() {
        if (currSize > 0) {
            currSize--;
        }
        return array[currSize];
    }

    private void resize() {
        capacity *= 2;
        int[] newArray = new int[capacity];
        for (int i = 0; i < array.length; i++) {
            newArray[i] = array[i];
        }
        array = newArray;
    }

    public int getSize() {
        return currSize;
    }

    public int getCapacity() {
        return capacity;
    }
}
