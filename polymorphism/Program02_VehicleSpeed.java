class Vehicle {
    protected int speed = 0;

    void speedUp() {
        speed += 5;
    }

    void showSpeed() {
        System.out.println("Current speed: " + speed + " km/h");
    }
}

class Car extends Vehicle {
    @Override
    void speedUp() {
        speed += 20;
    }
}

class Bicycle extends Vehicle {
    @Override
    void speedUp() {
        speed += 5;
    }
}

public class Program02_VehicleSpeed {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle bicycle = new Bicycle();

        car.speedUp();
        bicycle.speedUp();

        System.out.print("Car - ");
        car.showSpeed();
        System.out.print("Bicycle - ");
        bicycle.showSpeed();
    }
}