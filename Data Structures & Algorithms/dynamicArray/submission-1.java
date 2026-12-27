class DynamicArray {
    int[] array;
    int size;
    int capacity;

    public DynamicArray(int capacity) {
        this.capacity = capacity;
        size = 0;
        array = new int[capacity];
    }

    public int get(int i) {
        return array[i];
    }

    public void set(int i, int n) {
        array[i] = n;
    }

    public void pushback(int n) {
        if (size == capacity) {
            resize();
        }

        array[size] = n;
        size++;
    }

    public int popback() {
        if (size > 0) {
            size--;
        }

        return array[size];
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
        return size;
    }

    public int getCapacity() {
        return capacity;
    }
}
