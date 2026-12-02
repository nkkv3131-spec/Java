abstract class Vehicle {
    protected String make;
    protected String model;
    protected int year;
    protected String fuelType;

    Vehicle(String make, String model, int year, String fuelType) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelType = fuelType;
    }

    void displayDetails() {
        System.out.println(year + " " + make + " " + model
            + " | Fuel: " + fuelType);
    }

    // Fuel efficiency is measured in kilometres per litre.
    abstract double calculateFuelEfficiency();

    // Distance travelled = fuel used x fuel efficiency.
    double calculateDistanceTraveled(double fuelUsedLitres) {
        if (fuelUsedLitres < 0) {
            throw new IllegalArgumentException("Fuel used cannot be negative.");
        }
        return fuelUsedLitres * calculateFuelEfficiency();
    }

    abstract double getMaximumSpeed();
}

class Truck extends Vehicle {
    Truck(String make, String model, int year, String fuelType) {
        super(make, model, year, fuelType);
    }

    @Override
    double calculateFuelEfficiency() {
        return 6.0;
    }

    @Override
    double getMaximumSpeed() {
        return 120.0;
    }
}

class Car extends Vehicle {
    Car(String make, String model, int year, String fuelType) {
        super(make, model, year, fuelType);
    }

    @Override
    double calculateFuelEfficiency() {
        return 15.0;
    }

    @Override
    double getMaximumSpeed() {
        return 200.0;
    }
}

class Motorcycle extends Vehicle {
    Motorcycle(String make, String model, int year, String fuelType) {
        super(make, model, year, fuelType);
    }

    @Override
    double calculateFuelEfficiency() {
        return 35.0;
    }

    @Override
    double getMaximumSpeed() {
        return 180.0;
    }
}

public class Program09_VehicleHierarchy {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Truck("Volvo", "FH", 2022, "Diesel"),
            new Car("Toyota", "Corolla", 2023, "Petrol"),
            new Motorcycle("Honda", "CBR", 2024, "Petrol")
        };

        for (Vehicle vehicle : vehicles) {
            vehicle.displayDetails();
            System.out.printf("Fuel efficiency: %.2f km/L%n",
                vehicle.calculateFuelEfficiency());
            System.out.printf("Distance with 10 litres: %.2f km%n",
                vehicle.calculateDistanceTraveled(10));
            System.out.printf("Maximum speed: %.2f km/h%n%n",
                vehicle.getMaximumSpeed());
        }
    }
}