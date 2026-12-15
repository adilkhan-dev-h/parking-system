
public abstract class Vehicle implements Billable {
    private String plate;
    private String brand;

    // Перегрузка конструкторов
    public Vehicle(String plate, String brand) {
        setPlate(plate);
        setBrand(brand);
    }

    public Vehicle(String plate) {
        this(plate, "Не указана");
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        if (plate != null && !plate.trim().isEmpty()) {
            this.plate = plate.trim().toUpperCase();
        } else if (this.plate == null) {
            this.plate = "БЕЗ НОМЕРА";
        }
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand != null && !brand.trim().isEmpty()) {
            this.brand = brand.trim();
        } else if (this.brand == null) {
            this.brand = "Не указана";
        }
    }


    public abstract double getHourlyRate();

    public abstract int getSize();

    @Override
    public abstract String getType();

    @Override
    public double calculateCost(int hours) {
        if (hours <= 0) {
            return 0;
        }
        return getHourlyRate() * hours;
    }


    public double calculateCost(int hours, boolean withDiscount) {
        double cost = calculateCost(hours);
        if (withDiscount) {
            cost = cost * 0.9;
        }
        return cost;
    }

    @Override
    public String toString() {
        return getType() + " " + brand + " [" + plate + "]";
    }
}
