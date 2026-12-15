
public class Car extends Vehicle {

    public Car(String plate, String brand) {
        super(plate, brand);
    }

    public Car(String plate) {
        super(plate);
    }

    @Override
    public double getHourlyRate() {
        return 50;
    }

    @Override
    public int getSize() {
        return 2;
    }

    @Override
    public String getType() {
        return "Легковой";
    }


    @Override
    public double calculateCost(int hours) {
        double cost = super.calculateCost(hours);
        if (hours >= 5) {
            cost = cost * 0.9;
        }
        return cost;
    }
}
