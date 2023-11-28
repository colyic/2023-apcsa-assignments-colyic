public class OrderedArrayList<T extends Comparable> extends NoNullArrayList<T> {
    public OrderedArrayList() {

    }

    public OrderedArrayList(int initialCapacity) {
        super(initialCapacity);
    }

    @Override
    public boolean add(T t) {
        for (int i = 0; i < this.size(); i++) {
            return true;
        }
    }

    @Override
    public T set(int index, T t) {
        super.set(index, t);
        return t;
    }
}
