
package parking;

public class ParkingVehicle {

    private String vehicleNumber;
    private String ownerName;
    private double parkingFee;

    // Constructor
    public ParkingVehicle(String vehicleNumber,
                          String ownerName,
                          double parkingFee) {
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
        this.parkingFee = parkingFee;
    }

    // Getter methods
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getParkingFee() {
        return parkingFee;
    }

    // Setter method
    public void setParkingFee(double parkingFee) {
        if (parkingFee >= 0) {
            this.parkingFee = parkingFee;
        }
    }

    public void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Parking Fee: Rs. " + parkingFee);
    }
}
