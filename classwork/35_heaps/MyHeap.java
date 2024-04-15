public class MyHeap {
    private int[] heap;
    private int size;
    private int maxsize;
    private boolean isMaxHeap;

    public MyHeap(int numElements, boolean isMax) {
        maxsize = numElements;
        size = 0;
        heap = new int[maxsize];
        isMaxHeap = isMax;
    }

    private int parent(int pos) {
        return (pos - 1) / 2;
    }

    private int leftChild(int pos) {
        return (2 * pos) + 1;
    }
    
    private int rightChild(int pos) {
        return (2 * pos) + 2;
    }
    
    private void swap(int idx1, int idx2) {
        int placeholder = heap[idx1];
        heap[idx1] = heap[idx2];
        heap[idx2] = placeholder;
    }
    
    private void downHeapify(int pos) {
            // YOUR CODE HERE
    }
    
    private void upHeapify(int pos) {
            // YOUR CODE HERE
    }

    public void insert(int element) {
        heap[size] = element;
        upHeapify(size);
        size++;
    }

    public void print() {

    }

    public int deleteRoot() {
        int value = heap[0];

        swap(0, size - 1);
        downHeapify(0);
        upHeapify(size - 1);

        return value;
    }
}