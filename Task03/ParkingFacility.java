
import java.util.Arrays;

public class ParkingFacility {

    private String[][] slots;

    public ParkingFacility(int[] slotsPerFloor) {
        slots = new String[slotsPerFloor.length][];

        for (int i = 0; i < slotsPerFloor.length; i++) {
            slots[i] = new String[slotsPerFloor[i]];
        }
    }

    public int[] allocate(String vehicleNumber) {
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

    public boolean release(int floor, int slot) {
        if (floor < 0 || floor >= slots.length ||
            slot < 0 || slot >= slots[floor].length ||
            slots[floor][slot] == null) {
            return false;
        }

        slots[floor][slot] = null;
        return true;
    }

    public static void main(String[] args) {
        ParkingFacility parking = new ParkingFacility(
            new int[]{2, 1}
        );

        System.out.println(Arrays.toString(parking.allocate("TN01A1")));
        System.out.println(Arrays.toString(parking.allocate("TN02B2")));
        System.out.println(Arrays.toString(parking.allocate("TN03C3")));
        System.out.println(parking.allocate("TN04D4"));

        System.out.println(
            parking.release(0, 1) + " " +
            parking.release(0, 1) + " " +
            parking.release(5, 0)
        );

        System.out.println(Arrays.toString(parking.allocate("TN04D4")));
    }
}
