public class SuperArray {
    private int size;
    private String[] data;

    public SuperArray() {
    }

    public SuperArray(int initialCapacity) {
        data = new String[initialCapacity];
    }

    public void add(String str) {
        data[size] = str;
        size++;
    }

    public void print() {
        String str = "[";

        for (int i = 0; i < size; i++) {
            if (data[i] != null) {
                str += data[i];
                if (i != size - 1) {
                    str += ", ";
                }
            }
        }
        
        str += "]";
        System.out.println(str);
    }
}
