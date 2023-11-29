public class OrderedArrayList<T extends Comparable> extends NoNullArrayList<T> {
    public OrderedArrayList() {

    }

    public OrderedArrayList(int initialCapacity) {
        super(initialCapacity);
    }

    @Override
    public boolean add(T t) {
        for (int i = 0; i < this.size(); i++) {
            if (t.compareTo(this.get(i)) < 0) {
                super.add(i, t);
                return true;
            }
        }
        super.add(t);
        return true;
    }

    @Override 
    public void add(int index, T t) {
        add(t);
    }

    @Override
    public T set(int index, T t) {
        remove(index);
        add(t);
        return t;
    }
}
