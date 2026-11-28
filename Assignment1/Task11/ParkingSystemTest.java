
import java.util.Arrays;

class ParkingSystem {

    private String[][] slots;

    ParkingSystem(int[] slotsPerFloor) {

        slots = new String[slotsPerFloor.length][];

        for (int i = 0; i < slotsPerFloor.length; i++) {
            if (slotsPerFloor[i] < 0) {
                throw new IllegalArgumentException(
                    "Slot count cannot be negative"
                );
            }

            slots[i] = new String[slotsPerFloor[i]];
        }
    }

    // Allocate the first available parking slot
    public int[] allocate(String vehicleNumber) {

        if (vehicleNumber == null || vehicleNumber.trim().isEmpty()) {
            return null;
        }

        for (int floor = 0; floor < slots.length; floor++) {

            for (int slot = 0; slot < slots[floor].length; slot++) {

                if (slots[floor][slot] == null) {
                    slots[floor][slot] = vehicleNumber;
                    return new int[]{floor, slot};
                }
            }
        }

        return null;
    }

    // Release an occupied parking slot
    public boolean release(int floor, int slot) {

        if (floor < 0 || floor >= slots.length) {
            return false;
        }

        if (slot < 0 || slot >= slots[floor].length) {
            return false;
        }

        if (slots[floor][slot] == null) {
            return false;
        }

        slots[floor][slot] = null;
        return true;
    }

    public void displayParkingSlots() {

        System.out.println("Current Parking Status:");

        for (int i = 0; i < slots.length; i++) {
            System.out.println(
                "Floor " + i + ": " + Arrays.toString(slots[i])
            );
        }
    }
}

public class ParkingSystemTest {

    static int passed = 0;
    static int failed = 0;

    static void check(String testName, boolean result) {

        if (result) {
            passed++;
            System.out.println(testName + " : PASS");
        } else {
            failed++;
            System.out.println(testName + " : FAIL");
        }
    }

    public static void main(String[] args) {

        ParkingSystem parking =
            new ParkingSystem(new int[]{2, 1});

        System.out.println("CAMPUS SMART-PARKING SYSTEM");
        System.out.println("===========================");

        // Normal test cases
        int[] slot1 = parking.allocate("TN01A1234");
        check("TC01 - Allocate first vehicle",
              Arrays.equals(slot1, new int[]{0, 0}));

        int[] slot2 = parking.allocate("TN02B5678");
        check("TC02 - Allocate second vehicle",
              Arrays.equals(slot2, new int[]{0, 1}));

        int[] slot3 = parking.allocate("TN03C9012");
        check("TC03 - Allocate vehicle on second floor",
              Arrays.equals(slot3, new int[]{1, 0}));

        // Boundary test: parking full
        int[] slot4 = parking.allocate("TN04D3456");
        check("TC04 - Check full parking capacity",
              slot4 == null);

        // Release and reallocate
        check("TC05 - Release occupied slot",
              parking.release(0, 1));

        int[] slot5 = parking.allocate("TN04D3456");
        check("TC06 - Reallocate released slot",
              Arrays.equals(slot5, new int[]{0, 1}));

        // Invalid input test cases
        check("TC07 - Invalid floor number",
              !parking.release(5, 0));

        check("TC08 - Invalid slot number",
              !parking.release(0, 5));

        check("TC09 - Release empty slot",
              !parking.release(0, 0));

        check("TC10 - Empty vehicle number",
              parking.allocate("") == null);

        check("TC11 - Null vehicle number",
              parking.allocate(null) == null);

        System.out.println("\nFINAL PARKING STATUS");
        parking.displayParkingSlots();

        System.out.println("\nTEST SUMMARY");
        System.out.println("Total Tests: " + (passed + failed));
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed == 0) {
            System.out.println("Overall Result: ALL TESTS PASSED");
        } else {
            System.out.println("Overall Result: SOME TESTS FAILED");
        }
    }
}
