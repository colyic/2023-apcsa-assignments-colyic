1. Yes, because the method getArea() is undefined for the type Shape. However, if you add a getArea() method to Shape, it will work because at run time, it will use the actual (run-time) type Rectangle, which means it will use getArea() from Rectangle.
2. No, because you cannot instantiate an abstract class.

4. There will be an error in Rectangle because it must implement getArea().
5. It will work because it does not need to be implemented in Shape.
