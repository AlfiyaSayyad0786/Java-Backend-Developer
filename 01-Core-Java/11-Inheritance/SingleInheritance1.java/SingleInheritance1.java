
class Vehicle {

    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle {

    void drive() {
        System.out.println("Car is driving");
    }
}

public class SingleInheritance1 {

    public static void main(String[] args) {

        Car obj = new Car();

        obj.start();
        obj.drive();
    }
}
