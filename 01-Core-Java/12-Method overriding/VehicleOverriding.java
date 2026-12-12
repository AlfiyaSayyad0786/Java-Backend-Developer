
class Vehicle {

    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Bike extends Vehicle {

    @Override
    void start() {
        System.out.println("Bike starting with a button");
    }
}

public class VehicleOverriding {

    public static void main(String[] args) {

        Bike obj = new Bike();

        obj.start();
    }
}
