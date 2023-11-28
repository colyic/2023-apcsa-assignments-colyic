import java.util.ArrayList;

public class NoNullArrayList<T> extends ArrayList<T> {
    public NoNullArrayList() {

    }

    public NoNullArrayList(int initialCapacity) {
        super(initialCapacity);
    }

    @Override
    public boolean add(T t) {
        if (t != null) {
            super.add(t);
            return true;
        }
        throw new IllegalArgumentException();
    }

    @Override
    public T set(int index, T t) {
        if (t != null) {
            T 
            super.set(index, t);
            return t;
        }
        throw new IllegalArgumentException();
    }
}
