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
    public void add(int index, T t) {
        if (t != null) {
            super.add(index, t);
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override
    public T set(int index, T t) {
        if (t != null) {
            T old = super.get(index);
            super.set(index, t);
            return old;
        }
        throw new IllegalArgumentException();
    }
}
