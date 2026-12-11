/* 
 * Class definition
 * A class is a blueprint that describes the properties
 * and dehaviors that objects will have
 */
public class Car {
    //Attributes (data members)
    String color;
    String model;
    int year;

    //Constructor
    public Car(String color, String model, int year) {
        this.color = color;
        this.model = model;
        this.year = year;
    }

    // Method (behavior)
    public void displayInfo() {
        System.out.println("Year: " + year);
        System.out.println("Model: " + model);
        System.out.println("Color: " + color);
        System.out.println();
    }
}