public class Driver {
    public static void main(String[] args) {
        // Create a Car object
        Car car = new Car("Lamborghini", 234);
        
        // Print out the model
        System.out.println(car.getModel());
        
        // Print out the fuelLevel
        System.out.println(car.getModel());
        
        // Print how many miles are left with 23 mpg
        System.out.println(car.milesLeft(23));
        
        // Print the object
        System.out.println(car);
        
        // Create an ElectricCar object
        ElectricCar electricCar = new ElectricCar("Tesla", 52);
        
        // Print out the model
        System.out.println(electricCar.getModel());
        
        // Print out the fuelLevel
        System.out.println(electricCar.getFuelLevel());
        
        // Print how many miles are left with 400 miles per charge
        System.out.println(electricCar.milesLeft(400));

        // Print the object
        System.out.println(electricCar);
    }
}