class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}
class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts with a key");
    }
}
public class VehicleExample {
    public static void main(String[] args) {

        Vehicle obj = new Car();
        obj.start();
    }
}