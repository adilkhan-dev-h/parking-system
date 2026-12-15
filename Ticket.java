
public class Ticket {
    private int id;
    private Client client;
    private ParkingSpot spot;
    private int hours;
    private double cost;

    public Ticket(int id, Client client, ParkingSpot spot) {
        this.id = id;
        this.client = client;
        this.spot = spot;
        this.hours = 0;
        this.cost = 0;
    }

    public int getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public int getHours() {
        return hours;
    }

    public double getCost() {
        return cost;
    }

    public void close(int hours, double cost) {
        this.hours = hours;
        this.cost = cost;
    }

    @Override
    public String toString() {
        return String.format("Талон №%d | %s | место №%d | часов: %d | стоимость: %.2f сом",
                id, client.getName(), spot.getNumber(), hours, cost);
    }
}
