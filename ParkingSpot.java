
public class ParkingSpot {
    private int number;
    private int size;
    private Vehicle vehicle;

    public ParkingSpot(int number, int size) {
        this.number = number;
        this.size = size;
        this.vehicle = null;
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public boolean isFree() {
        return vehicle == null;
    }

    public boolean canFit(Vehicle v) {
        return v != null && isFree() && size >= v.getSize();
    }

    public boolean park(Vehicle v) {
        if (!canFit(v)) {
            return false;
        }
        vehicle = v;
        return true;
    }

    public Vehicle release() {
        Vehicle v = vehicle;
        vehicle = null;
        return v;
    }

    public String getSizeName() {
        if (size == 1) {
            return "малое";
        } else if (size == 2) {
            return "среднее";
        }
        return "большое";
    }

    @Override
    public String toString() {
        String state = isFree() ? "свободно" : "занято: " + vehicle;
        return "Место №" + number + " (" + getSizeName() + ") - " + state;
    }
}
