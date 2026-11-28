
class Vehicle {

    String vehicleNumber;
    String ownerName;

    Vehicle(String vehicleNumber, String ownerName) {
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;

        System.out.println("Vehicle Constructor Called");
    }

    void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Owner Name: " + ownerName);
    }
}

class Car extends Vehicle {

    int numberOfSeats;

    Car(String vehicleNumber, String ownerName, int numberOfSeats) {

        super(vehicleNumber, ownerName);

        this.numberOfSeats = numberOfSeats;

        System.out.println("Car Constructor Called");
    }

    void displayCarDetails() {
        super.displayDetails();

        System.out.println("Number of Seats: " + numberOfSeats);
    }
}

class ElectricCar extends Car {

    int batteryCapacity;

    ElectricCar(String vehicleNumber, String ownerName,
                int numberOfSeats, int batteryCapacity) {

        super(vehicleNumber, ownerName, numberOfSeats);

        this.batteryCapacity = batteryCapacity;

        System.out.println("ElectricCar Constructor Called");
    }

    void displayElectricCarDetails() {

        displayCarDetails();

        System.out.println("Battery Capacity: "
                           + batteryCapacity + " kWh");
    }
}

public class ParkingInheritance {

    public static void main(String[] args) {

        System.out.println("Creating Electric Car Object");
        System.out.println("----------------------------");

        ElectricCar car = new ElectricCar(
            "TN01A1234",
            "Blessika",
            5,
            75
        );

        System.out.println("\nElectric Car Details");
        System.out.println("----------------------------");

        car.displayElectricCarDetails();
    }
}
