public class Triangle extends Shape {
    public Triangle(double width, double height) {
        super(width, height);
    }

    public double getArea() {
        return 0.5 * getWidth() * getHeight();
    }
}
