
import java.util.Objects;

class Vehicle {

    String vehicleNumber;
    String ownerName;

    Vehicle(String vehicleNumber, String ownerName) {
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
    }

    void calculateParkingFee() {
        System.out.println("General vehicle parking fee: Rs. 50");
    }

    final void displayParkingRules() {
        System.out.println("Parking is allowed only in assigned slots.");
    }

    @Override
    public String toString() {
        return "Vehicle Number: " + vehicleNumber
                + ", Owner Name: " + ownerName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Vehicle)) {
            return false;
        }

        Vehicle other = (Vehicle) obj;

        return Objects.equals(vehicleNumber, other.vehicleNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vehicleNumber);
    }
}

class TwoWheeler extends Vehicle {

    TwoWheeler(String vehicleNumber, String ownerName) {
        super(vehicleNumber, ownerName);
    }

    @Override
    void calculateParkingFee() {
        System.out.println("Two-wheeler parking fee: Rs. 30");
    }
}

class Car extends Vehicle {

    Car(String vehicleNumber, String ownerName) {
        super(vehicleNumber, ownerName);
    }

    @Override
    void calculateParkingFee() {
        System.out.println("Car parking fee: Rs. 90");
    }
}

public class ParkingOverride {

    public static void main(String[] args) {

        TwoWheeler bike =
            new TwoWheeler("TN01A1234", "Rahul");

        Car car =
            new Car("TN02B5678", "Arun");

        Vehicle anotherBike =
            new TwoWheeler("TN01A1234", "Rahul");

        System.out.println("Parking Fee Details");
        System.out.println("----------------------");

        bike.calculateParkingFee();
        car.calculateParkingFee();

        System.out.println("\nVehicle Information");
        System.out.println(bike);

        System.out.println("\nEquality Check");
        System.out.println("Same registration number: "
                           + bike.equals(anotherBike));

        System.out.println("Hash codes are equal: "
                           + (bike.hashCode() == anotherBike.hashCode()));

        System.out.println("\nParking Rules");
        bike.displayParkingRules();
    }
}

