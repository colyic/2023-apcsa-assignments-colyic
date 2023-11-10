public class Driver {
    public static void main(String[] args) {
        Circle circle = new Circle(4);
        System.out.println(circle.getArea());

        Cylinder cylinder = new Cylinder(4, 2);
        System.out.println(cylinder.getVolume());
        System.out.println(cylinder.getArea());
    }
}
