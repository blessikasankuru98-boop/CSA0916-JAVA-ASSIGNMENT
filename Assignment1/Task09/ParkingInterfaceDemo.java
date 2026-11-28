
interface Parkable {

    void parkVehicle();

    void removeVehicle();
}

interface Chargeable {

    void chargeVehicle();

    double calculateChargingCost(double units);
}

// Abstract class
abstract class Vehicle implements Parkable {

    String vehicleNumber;
    String ownerName;

    Vehicle(String vehicleNumber, String ownerName) {
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
    }

    abstract double calculateParkingFee();

    void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Owner Name: " + ownerName);
    }
}

// Car class
class Car extends Vehicle {

    Car(String vehicleNumber, String ownerName) {
        super(vehicleNumber, ownerName);
    }

    @Override
    double calculateParkingFee() {
        return 90.0;
    }

    @Override
    public void parkVehicle() {
        System.out.println("Car parked successfully.");
    }

    @Override
    public void removeVehicle() {
        System.out.println("Car removed from parking.");
    }
}

// Electric car class
class ElectricCar extends Vehicle implements Chargeable {

    ElectricCar(String vehicleNumber, String ownerName) {
        super(vehicleNumber, ownerName);
    }

    @Override
    double calculateParkingFee() {
        return 90.0;
    }

    @Override
    public void parkVehicle() {
        System.out.println("Electric car parked in charging slot.");
    }

    @Override
    public void removeVehicle() {
        System.out.println("Electric car removed from charging slot.");
    }

    @Override
    public void chargeVehicle() {
        System.out.println("Electric car charging started.");
    }

    @Override
    public double calculateChargingCost(double units) {
        return units * 10.0;
    }
}

// Main class
public class ParkingInterfaceDemo {

    public static void main(String[] args) {

        System.out.println("CAMPUS SMART-PARKING SYSTEM");
        System.out.println("---------------------------");

        Car car = new Car("TN01A1234", "Rahul");

        car.displayDetails();
        car.parkVehicle();

        System.out.println("Parking Fee: Rs. "
                           + car.calculateParkingFee());

        car.removeVehicle();

        System.out.println();

        ElectricCar ev =
            new ElectricCar("TN02B5678", "Arun");

        ev.displayDetails();
        ev.parkVehicle();
        ev.chargeVehicle();

        System.out.println("Parking Fee: Rs. "
                           + ev.calculateParkingFee());

        System.out.println("Charging Cost: Rs. "
                           + ev.calculateChargingCost(5));

        ev.removeVehicle();
    }
}
