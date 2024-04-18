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
        int leftChild = leftChild(pos);
        int rightChild = rightChild(pos);

        if (isMaxHeap) {
            if (leftChild < size && heap[pos] < heap[leftChild]) {
                swap(pos, leftChild);
                downHeapify(leftChild);
            }
            
            if (rightChild < size && heap[pos] < heap[rightChild]) {
                swap(pos, rightChild);
                downHeapify(rightChild);
            }
        } else {
            if (leftChild < size && heap[pos] > heap[leftChild]) {
                swap(pos, leftChild);
                downHeapify(leftChild);
            }
            
            if (rightChild < size && heap[pos] > heap[rightChild]) {
                swap(pos, rightChild);
                downHeapify(rightChild);
            }
        }
    }
    
    private void upHeapify(int pos) {
        int parent = parent(pos);

        if (isMaxHeap) {
            if (heap[pos] > heap[parent]) {
                swap(pos, parent);
                upHeapify(parent);
            }
        } else {
            if (heap[pos] < heap[parent]) {
                swap(pos, parent);
                upHeapify(parent);
            }
        }
    }

    public void insert(int element) {
        heap[size] = element;
        upHeapify(size);
        size++;
    }

    public void print() {
        int rowSize = 1;
        int rowIndex = 0;
        int index = 0;

        while (index < size) {
            if (rowIndex < rowSize) {
                System.out.print(heap[index] + " ");
                index++;
                rowIndex++;
            } else {
                rowSize *= 2;
                rowIndex = 0;
                System.out.println();
            }
        }

        
    }

    public int deleteRoot() {
        int value = heap[0];

        swap(0, size - 1);
        heap[size - 1] = 0;
        size--;

        downHeapify(0);

        return value;
    }

    public int[] heapSort() {
        int[] arr = new int[size];
        downHeapify(0);

        while (size > 0) {
            arr[size - 1] = deleteRoot();
        }
        
        return arr;
    }
}