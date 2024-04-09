import java.util.ArrayDeque;

public class Frontier {
    @SuppressWarnings("rawtypes")
    private ArrayDeque frontier;
    
    public Frontier() {
        frontier = new ArrayDeque<int[]>();
    }

    public int size() {
        return frontier.size();
    }

    @SuppressWarnings("unchecked")
    public void add(int[] location) {
        frontier.add(location);
    }

    public int[] remove() {
        return (int[]) frontier.remove();
    }
}
