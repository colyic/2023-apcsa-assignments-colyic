public class Point {
    private int x = 0;
    private int y = 0;

    public Point (int x, int y) {
        this.x = x;
        this.y = y;
    }

    public double distanceTo(Point point2) {
        return Math.sqrt(Math.pow((y - point2.y), 2) + Math.pow((x - point2.x), 2));
    }
}
