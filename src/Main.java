/*
 * Demonstrating the Difference Between Classes and Objects
 */
public class Main {

    public static void main(String[] args) {

        // Car is a CLASS (blueprint)
        // No actual car exist until an object is created.

        // car1 is an OBJECT (Instance of Car class)
        Car car1 = new Car("Red", "Honda Civic", 2024);

        // car2 is another OBJECT created from the same class
        Car car2 = new Car("Blue", "Toyota Camry", 2023);

        //Calling methods on objects
        System.out.println("Car 1 Information:");
        car1.displayInfo();

        System.out.println("Car 2 Information:");
        car2.displayInfo();

        /*
         * Class = Blueprint
         * Object = Actual instance created from the blueprint
         * 
         * Car -> Class
         * car1 and car2 -> Objects
         */
    }
}