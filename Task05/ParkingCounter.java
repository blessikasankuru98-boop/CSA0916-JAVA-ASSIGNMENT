
class ParkingCounter {

    int ticketId;
    String vehicleNumber;

    // Static variable shared by all objects
    static int totalVehicles = 0;

    // Static block
    static {
        System.out.println("Parking System Initialized");
    }

    // Constructor
    ParkingCounter(int ticketId, String vehicleNumber) {
        this.ticketId = ticketId;
        this.vehicleNumber = vehicleNumber;
        totalVehicles++;
    }

    // Static method
    static void displayTotalVehicles() {
        System.out.println("Total Vehicles Parked: " + totalVehicles);
    }

    // Instance method
    void displayDetails() {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Vehicle Number: " + vehicleNumber);
    }

    public static void main(String[] args) {

        ParkingCounter vehicle1 =
            new ParkingCounter(101, "TN01A1234");

        ParkingCounter vehicle2 =
            new ParkingCounter(102, "TN02B5678");

        ParkingCounter vehicle3 =
            new ParkingCounter(103, "TN03C9012");

        vehicle1.displayDetails();
        vehicle2.displayDetails();
        vehicle3.displayDetails();

        displayTotalVehicles();

        // Passing an object to a method
        showVehicle(vehicle1);

        // Demonstrating garbage collection
        vehicle3 = null;
        System.gc();

        System.out.println("Garbage collection requested");
    }

    // Method that receives an object
    static void showVehicle(ParkingCounter vehicle) {
        System.out.println("Vehicle passed to method: "
                           + vehicle.vehicleNumber);
    }
}
