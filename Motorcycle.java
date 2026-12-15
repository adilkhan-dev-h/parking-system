
public class Motorcycle extends Vehicle {

    public Motorcycle(String plate, String brand) {
        super(plate, brand);
    }

    public Motorcycle(String plate) {
        super(plate);
    }

    @Override
    public double getHourlyRate() {
        return 25;
    }

    @Override
    public int getSize() {
        return 1;
    }

    @Override
    public String getType() {
        return "Мотоцикл";
    }
}
