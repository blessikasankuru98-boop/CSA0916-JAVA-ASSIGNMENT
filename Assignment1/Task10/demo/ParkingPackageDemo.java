
package demo;

import parking.ParkingVehicle;

public class ParkingPackageDemo {

    public static void main(String[] args) {

        ParkingVehicle vehicle = new ParkingVehicle(
            "TN01A1234",
            "Rahul",
            90.0
        );

        System.out.println("CAMPUS SMART-PARKING SYSTEM");
        System.out.println("---------------------------");

        vehicle.displayDetails();

        // Updating parking fee using setter
        vehicle.setParkingFee(120.0);

        System.out.println("\nUpdated Parking Details");
        vehicle.displayDetails();

        // Wrapper class and autoboxing
        int parkingHours = 3;

        Integer hours = parkingHours;

        // Unboxing
        int actualHours = hours;

        // Parsing String into Integer
        String input = "150";
        Integer fee = Integer.parseInt(input);

        System.out.println("\nWrapper Class Demonstration");
        System.out.println("Parking Hours: " + hours);
        System.out.println("Actual Hours: " + actualHours);
        System.out.println("Converted Fee: Rs. " + fee);

        double totalFee = actualHours * fee;

        System.out.println("Total Fee: Rs. " + totalFee);
    }
}
