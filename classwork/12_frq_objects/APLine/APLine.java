public class APLine {
    private double a, b, c;

    public APLine(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double getSlope() {
        return (-1 * a) / b;
    }

    public boolean isOnLine(int x, int y) {
        if (((a * x) + (b * y) + c) == 0) {
            return true;
        }
        return false;
    }
}
