import java.util.Arrays;

public class Driver{
    public static void main(String[] arg) {
      	// This is a max heap
        MyHeap heap = new MyHeap(14, true);
        heap.insert(10);
        heap.insert(7);
        heap.insert(26);
        heap.insert(8);
        heap.insert(1);
        heap.insert(20);
        heap.insert(15);

        // heap.print();
        // heap.deleteRoot();
        // heap.print();

        int[] sorted = heap.heapSort();
        System.out.println(Arrays.toString(sorted));
    }
}