public class Driver {
    public static double distance(Point a, Point b) {
        return Point.distance(a, b);
    }

    public static void main(String[]args){
        Point point1 = new Point(4, 6);
        Point point2 = new Point(-2, 4);
        Point point3 = new Point(point1);

        System.out.println(distance(point1, point2));
        System.out.println(Point.distance(point1, point2));
        System.out.println(point3.distanceTo(point2));
    }
}


/* There are 3 different distance method called in the main method:
*  1. distance(point1, point2)
*  2. Point.distance(point1, point2)
*  3. point1.distanceTo(point2)
*  
*  For each of those methods respond the following questions:
*  1. Where is the method implemented (which class)? Justify your answer.
*    The first method is implemented in Driver, because it doesn't call from a class. The second and third one are in Point, because they use the class Point and an object.
*  2. Is the method static or non-static? Justify your answer.
*    Methods one and two are static while method three is non-static; method one is static, because a method must be static to be called in a static main. Method two is static, because it is called on the class Point. Method three is non-static, because it is being called on an instance of Point.
*/
