public class Point {
    private double x = 0;
    private double y = 0;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Point(Point point) {
        this.x = point.x;
        this.y = point.y;
    }

    public String toString(Point point) {
        return "(" + point.x + ", " + point.y + ")";
    }

    public static double distance(Point a, Point b) {
        return Math.sqrt(Math.pow((a.y - b.y), 2) + Math.pow((a.x - b.x), 2));
    }

    public double distanceTo(Point point2) {
        return distance(this, point2);
    }
}
