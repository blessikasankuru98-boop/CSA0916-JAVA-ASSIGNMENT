
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

class ParkingLot {

    private String[][] floors;

    ParkingLot(int[] slotsPerFloor) {

        floors = new String[slotsPerFloor.length][];

        for (int i = 0; i < slotsPerFloor.length; i++) {
            floors[i] = new String[slotsPerFloor[i]];
        }
    }

    public int[] allocate(String vehicleNumber) {

        for (int i = 0; i < floors.length; i++) {
            for (int j = 0; j < floors[i].length; j++) {

                if (floors[i][j] == null) {
                    floors[i][j] = vehicleNumber;
                    return new int[]{i, j};
                }
            }
        }

        return null;
    }

    public void displayCapacity() {

        System.out.println("\nPARKING FLOOR CAPACITY");

        for (int i = 0; i < floors.length; i++) {
            System.out.println(
                "Floor " + (i + 1) + ": " + floors[i].length + " slots"
            );
        }
    }
}

class ParkingFeeCalculator {

    static double calculateFee(
        String vehicleType,
        int hours,
        LocalTime entryTime
    ) {

        if (hours <= 0) {
            return 0;
        }

        switch (vehicleType.toLowerCase()) {

            case "ebike":
                return 20.0;

            case "car":
                return hours * 90.0;

            case "deliveryvan":

                if (!entryTime.isBefore(LocalTime.of(9, 0))
                    && entryTime.isBefore(LocalTime.of(17, 0))) {

                    return hours * 180.0;
                }

                return hours * 90.0;

            case "visitor":
                return hours * 100.0;

            default:
                return 0;
        }
    }
}

class VisitorPass {

    private String visitorName;
    private String vehicleNumber;
    private LocalDate validDate;

    VisitorPass(String visitorName, String vehicleNumber,
                LocalDate validDate) {

        this.visitorName = visitorName;
        this.vehicleNumber = vehicleNumber;
        this.validDate = validDate;
    }

    boolean isValid(LocalDate date) {
        return validDate.equals(date);
    }

    void displayPass() {
        System.out.println("Visitor Name: " + visitorName);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Valid Date: " + validDate);
    }
}

public class ParkingDesignChallenge {

    public static void main(String[] args) {

        // Five floors with variable slot counts
        int[] capacity = {3, 4, 2, 5, 3};

        ParkingLot parking = new ParkingLot(capacity);

        System.out.println("CAMPUS SMART-PARKING SYSTEM");
        System.out.println("===========================");

        parking.displayCapacity();

        // Vehicle allocation
        System.out.println("\nVEHICLE ALLOCATION");

        int[] slot1 = parking.allocate("EB01A1234");
        int[] slot2 = parking.allocate("TN01B5678");
        int[] slot3 = parking.allocate("DV01C9012");

        System.out.println("E-Bike Slot: "
            + java.util.Arrays.toString(slot1));

        System.out.println("Car Slot: "
            + java.util.Arrays.toString(slot2));

        System.out.println("Delivery Van Slot: "
            + java.util.Arrays.toString(slot3));

        // E-bike fee
        double ebikeFee = ParkingFeeCalculator.calculateFee(
            "ebike", 3, LocalTime.of(10, 0)
        );

        System.out.println("\nE-BIKE PARKING FEE: Rs. " + ebikeFee);

        // Car fee
        double carFee = ParkingFeeCalculator.calculateFee(
            "car", 2, LocalTime.of(11, 0)
        );

        System.out.println("CAR PARKING FEE: Rs. " + carFee);

        // Delivery van fee during 9 AM to 5 PM
        double vanFee = ParkingFeeCalculator.calculateFee(
            "deliveryvan", 2, LocalTime.of(10, 0)
        );

        System.out.println("DELIVERY VAN FEE: Rs. " + vanFee);

        // Visitor one-day pass
        VisitorPass pass = new VisitorPass(
            "Rahul",
            "TN04D3456",
            LocalDate.of(2026, 11, 15)
        );

        System.out.println("\nVISITOR ONE-DAY PASS");
        pass.displayPass();

        LocalDate today = LocalDate.of(2026, 11, 15);

        if (pass.isValid(today)) {
            System.out.println("Pass Status: VALID");
        } else {
            System.out.println("Pass Status: EXPIRED");
        }

        // Visitor fee
        double visitorFee = ParkingFeeCalculator.calculateFee(
            "visitor", 1, LocalTime.of(12, 0)
        );

        System.out.println("Visitor Parking Fee: Rs. " + visitorFee);

        System.out.println("\nDESIGN CHALLENGE COMPLETED");
    }
}
