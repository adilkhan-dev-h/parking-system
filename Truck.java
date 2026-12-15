
public class Truck extends Vehicle {
    private static final double SERVICE_FEE = 100;

    public Truck(String plate, String brand) {
        super(plate, brand);
    }

    public Truck(String plate) {
        super(plate);
    }

    @Override
    public double getHourlyRate() {
        return 120;
    }

    @Override
    public int getSize() {
        return 3;
    }

    @Override
    public String getType() {
        return "Грузовик";
    }


    @Override
    public double calculateCost(int hours) {
        if (hours <= 0) {
            return 0;
        }
        return super.calculateCost(hours) + SERVICE_FEE;
    }
}
