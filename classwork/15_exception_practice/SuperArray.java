public class SuperArray {
    private int size;
    private String[] data;

    public SuperArray() {
        data = new String[10];
        size = 0;
    }

    public SuperArray(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException();
        } else {
            data = new String[initialCapacity];
            size = 0;
        }
    }

    public boolean add(String str) {
        if (size >= data.length) {
            this.resize();
        }

        data[size] = str;
        size++;
        
        return true;
    }

    public int size() {
        return size;
    }

    public String toString() {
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
        return str;
    }

    public String get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        } 
        return data[index];
    }

    public String set(int index, String newValue) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        } else {
            String oldValue = data[index];

            data[index] = newValue;
            return oldValue;
        }
    }

    public String remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        } else {
            String oldValue = data[index];

            for (int i = index; i < size - 1; i++) {
                data[i] = data[i + 1];
            }

            size--;
            return oldValue;
        }
    }

    public boolean remove(String target) {
        for (int i = 0; i < size; i++) {
            if (data[i] == target) {
                this.remove(i);
                return true;   
            }
        }
        return false;
    }

    private void resize() {
        String[] newData = new String[data.length * 2  +1];

        for (int i = 0; i < data.length; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }


    public int indexOf(String target) {
        for (int i = 0; i < size; i++) {
            if (data[i] == target) {
                return i;   
            }
        }
        return -1;
    }

    public int lastIndexOf(String target) {
        for (int i = size; i > 0; i--) {
            if (data[i] == target) {
                return i;   
            }
        }
        return -1;
    }

    public void add(int index, String value) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        } else {
            size++;

            for (int i = size - 1; i > index; i--) {
                data[i] = data[i - 1];
            }
        }
    
        data[index] = value;
    }
}
