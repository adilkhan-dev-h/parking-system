
public class Client {
    private int id;
    private String name;
    private String phone;
    private double balance;
    private int points;
    private Vehicle vehicle;
    private boolean parked;

    public Client(int id, String name, String phone, Vehicle vehicle) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.vehicle = vehicle;
        this.balance = 0;
        this.points = 0;
        this.parked = false;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public double getBalance() {
        return balance;
    }

    public int getPoints() {
        return points;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public boolean isParked() {
        return parked;
    }

    public void setParked(boolean parked) {
        this.parked = parked;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount < 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public void addPoints(int p) {
        if (p > 0) {
            points += p;
        }
    }

    public boolean spendPoints(int p) {
        if (p <= 0 || p > points) {
            return false;
        }
        points -= p;
        return true;
    }

    @Override
    public String toString() {
        return String.format("ID %d | %s | тел. %s | %s | баланс: %.2f сом | баллы: %d | %s",
                id, name, phone, vehicle, balance, points,
                parked ? "на парковке" : "не на парковке");
    }
}
