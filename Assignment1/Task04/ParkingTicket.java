
class ParkingTicket {

    int ticketId;
    String vehicleNumber;
    String ownerType;
    double hourlyRate;

    // Default constructor
    ParkingTicket() {
        this(1001, "NOT ASSIGNED", "VISITOR", 50.0);
    }

    // Parameterized constructor
    ParkingTicket(int ticketId, String vehicleNumber) {
        this(ticketId, vehicleNumber, "VISITOR", 50.0);
    }

    // Fully parameterized constructor
    ParkingTicket(int ticketId, String vehicleNumber,
                  String ownerType, double hourlyRate) {

        this.ticketId = ticketId;
        this.vehicleNumber = vehicleNumber;
        this.ownerType = ownerType;
        this.hourlyRate = hourlyRate;
    }

    void displayTicket() {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Owner Type: " + ownerType);
        System.out.println("Hourly Rate: Rs. " + hourlyRate);
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {

        // Object using default constructor
        ParkingTicket ticket1 = new ParkingTicket();

        // Object using two-parameter constructor
        ParkingTicket ticket2 =
            new ParkingTicket(1002, "TN01A1234");

        // Object using fully parameterized constructor
        ParkingTicket ticket3 =
            new ParkingTicket(1003, "TN02B5678",
                              "STUDENT", 30.0);

        ticket1.displayTicket();
        ticket2.displayTicket();
        ticket3.displayTicket();
    }
}
