
import java.util.Objects;

// Interface
interface Chargeable {
    double calculateChargingFee();
}

// Abstract parent class
abstract class Vehicle {

    protected String registrationNumber;
    protected int parkingMinutes;

    Vehicle(String registrationNumber, int parkingMinutes) {
        this.registrationNumber = registrationNumber;
        this.parkingMinutes = parkingMinutes;
    }

    abstract double calculateFee();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Vehicle)) {
            return false;
        }

        Vehicle other = (Vehicle) obj;

        return Objects.equals(
            registrationNumber,
            other.registrationNumber
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(registrationNumber);
    }
}

// Two-wheeler class
class TwoWheeler extends Vehicle {

    TwoWheeler(String registrationNumber, int parkingMinutes) {
        super(registrationNumber, parkingMinutes);
    }

    @Override
    double calculateFee() {
        int hours = (parkingMinutes + 59) / 60;
        return hours * 30.0;
    }
}

// Car class
class Car extends Vehicle {

    Car(String registrationNumber, int parkingMinutes) {
        super(registrationNumber, parkingMinutes);
    }

    @Override
    double calculateFee() {
        int hours = (parkingMinutes + 59) / 60;
        return hours * 90.0;
    }
}

// Electric car class
class ElectricCar extends Car implements Chargeable {

    ElectricCar(String registrationNumber, int parkingMinutes) {
        super(registrationNumber, parkingMinutes);
    }

    @Override
    public double calculateChargingFee() {
        return 120.0;
    }

    @Override
    double calculateFee() {
        return super.calculateFee() + calculateChargingFee();
    }
}

// Main class
public class FeeDemo {

    // Compile-time polymorphism: method overloading
    static void displayFee(String vehicleNumber) {
        System.out.println("Vehicle: " + vehicleNumber);
    }

    static void displayFee(String vehicleNumber, double fee) {
        System.out.println(vehicleNumber + " -> Rs. " + fee);
    }

    public static void main(String[] args) {

        // Runtime polymorphism
        Vehicle v1 = new TwoWheeler("TN01A1", 60);
        Vehicle v2 = new Car("TN02B2", 60);
        Vehicle v3 = new ElectricCar("TN03C3", 60);

        System.out.println("Campus Smart-Parking Fee Details");
        System.out.println("--------------------------------");

        displayFee("TwoWheeler");
        displayFee(v1.registrationNumber, v1.calculateFee());

        displayFee("Car");
        displayFee(v2.registrationNumber, v2.calculateFee());

        displayFee("ElectricCar");
        displayFee(v3.registrationNumber, v3.calculateFee());

        // Equality check
        Vehicle anotherVehicle =
            new TwoWheeler("TN01A1", 120);

        System.out.println(v1.equals(anotherVehicle));
    }
}
