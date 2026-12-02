class Vehicle {
    void startEngine() {
        System.out.println("Vehicle engine starts.");
    }

    void stopEngine() {
        System.out.println("Vehicle engine stops.");
    }
}

class Car extends Vehicle {
    @Override
    void startEngine() {
        System.out.println("Car starts with a key or push-button ignition.");
    }

    @Override
    void stopEngine() {
        System.out.println("Car engine stops when the ignition is switched off.");
    }
}

class Motorcycle extends Vehicle {
    @Override
    void startEngine() {
        System.out.println("Motorcycle starts with its ignition switch and starter button.");
    }

    @Override
    void stopEngine() {
        System.out.println("Motorcycle stops when the engine kill switch is used.");
    }
}

public class Program11_VehicleEngine {
    public static void main(String[] args) {
        Vehicle[] vehicles = {new Car(), new Motorcycle()};

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.stopEngine();
        }
    }
}