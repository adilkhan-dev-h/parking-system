
public class ParkingLot {
    private static final int MAX_SPOTS = 30;
    private static final int MAX_CLIENTS = 50;
    private static final int MAX_ACTIVE = 30;
    private static final int MAX_HISTORY = 200;
    private static final int POINTS_FOR_DISCOUNT = 20;

    private ParkingSpot[] spots = new ParkingSpot[MAX_SPOTS];
    private int spotCount = 0;

    private Client[] clients = new Client[MAX_CLIENTS];
    private int clientCount = 0;

    private Ticket[] activeTickets = new Ticket[MAX_ACTIVE];
    private int activeCount = 0;

    private Ticket[] history = new Ticket[MAX_HISTORY];
    private int historyCount = 0;

    private int nextSpotNumber = 1;
    private int nextClientId = 1;
    private int nextTicketId = 1;
    private double totalRevenue = 0;

    public ParkingLot() {
        // Начальные места: 2 малых, 4 средних, 2 больших
        int[] sizes = {1, 1, 2, 2, 2, 2, 3, 3};
        for (int i = 0; i < sizes.length; i++) {
            addSpot(sizes[i]);
        }
    }


    public String addSpot(int size) {
        if (size < 1 || size > 3) {
            return "Ошибка: размер места должен быть от 1 до 3.";
        }
        if (spotCount >= MAX_SPOTS) {
            return "Ошибка: достигнут лимит мест (" + MAX_SPOTS + ").";
        }
        spots[spotCount] = new ParkingSpot(nextSpotNumber, size);
        spotCount++;
        int n = nextSpotNumber;
        nextSpotNumber++;
        return "Место №" + n + " добавлено.";
    }

    public ParkingSpot findSpotByNumber(int number) {
        for (int i = 0; i < spotCount; i++) {
            if (spots[i].getNumber() == number) {
                return spots[i];
            }
        }
        return null;
    }

    public String removeSpot(int number) {
        int index = -1;
        for (int i = 0; i < spotCount; i++) {
            if (spots[i].getNumber() == number) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            return "Ошибка: место №" + number + " не найдено.";
        }
        if (!spots[index].isFree()) {
            return "Ошибка: нельзя удалить занятое место.";
        }
        for (int i = index; i < spotCount - 1; i++) {
            spots[i] = spots[i + 1];
        }
        spots[spotCount - 1] = null;
        spotCount--;
        return "Место №" + number + " удалено.";
    }

    private ParkingSpot findFreeSpotFor(Vehicle v) {
        ParkingSpot best = null;
        for (int i = 0; i < spotCount; i++) {
            if (spots[i].canFit(v)) {
                if (best == null || spots[i].getSize() < best.getSize()) {
                    best = spots[i];
                }
            }
        }
        return best;
    }

    public void printAllSpots() {
        if (spotCount == 0) {
            System.out.println("Мест нет.");
            return;
        }
        for (int i = 0; i < spotCount; i++) {
            System.out.println(spots[i]);
        }
    }


    public void filterSpots(int status, int size) {
        int found = 0;
        for (int i = 0; i < spotCount; i++) {
            boolean okStatus = status == 0
                    || (status == 1 && spots[i].isFree())
                    || (status == 2 && !spots[i].isFree());
            boolean okSize = size == 0 || spots[i].getSize() == size;
            if (okStatus && okSize) {
                System.out.println(spots[i]);
                found++;
            }
        }
        if (found == 0) {
            System.out.println("Ничего не найдено.");
        }
    }



    public String registerClient(String name, String phone, int vehicleType, String plate, String brand) {
        if (clientCount >= MAX_CLIENTS) {
            return "Ошибка: достигнут лимит клиентов (" + MAX_CLIENTS + ").";
        }
        if (name == null || name.trim().isEmpty()) {
            return "Ошибка: имя не может быть пустым.";
        }
        if (plate == null || plate.trim().isEmpty()) {
            return "Ошибка: номер авто не может быть пустым.";
        }
        if (findClientByPlate(plate) != null) {
            return "Ошибка: автомобиль с таким номером уже зарегистрирован.";
        }
        Vehicle v;
        if (vehicleType == 1) {
            v = new Car(plate, brand);
        } else if (vehicleType == 2) {
            v = new Motorcycle(plate, brand);
        } else if (vehicleType == 3) {
            v = new Truck(plate, brand);
        } else {
            return "Ошибка: неизвестный тип транспорта.";
        }
        Client c = new Client(nextClientId, name.trim(), phone.trim(), v);
        clients[clientCount] = c;
        clientCount++;
        nextClientId++;
        return "Клиент зарегистрирован. Его ID: " + c.getId();
    }

    public Client findClientById(int id) {
        for (int i = 0; i < clientCount; i++) {
            if (clients[i].getId() == id) {
                return clients[i];
            }
        }
        return null;
    }

    public Client findClientByPlate(String plate) {
        if (plate == null) {
            return null;
        }
        String p = plate.trim().toUpperCase();
        for (int i = 0; i < clientCount; i++) {
            if (clients[i].getVehicle().getPlate().equals(p)) {
                return clients[i];
            }
        }
        return null;
    }

    public String removeClient(int id) {
        int index = -1;
        for (int i = 0; i < clientCount; i++) {
            if (clients[i].getId() == id) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            return "Ошибка: клиент с ID " + id + " не найден.";
        }
        if (clients[index].isParked()) {
            return "Ошибка: клиент сейчас на парковке, сначала оформите выезд.";
        }
        for (int i = index; i < clientCount - 1; i++) {
            clients[i] = clients[i + 1];
        }
        clients[clientCount - 1] = null;
        clientCount--;
        return "Клиент удалён.";
    }

    public void printAllClients() {
        if (clientCount == 0) {
            System.out.println("Клиентов нет.");
            return;
        }
        for (int i = 0; i < clientCount; i++) {
            System.out.println(clients[i]);
        }
    }

    // Фильтрация клиентов по минимальному балансу
    public void filterClientsByBalance(double minBalance) {
        int found = 0;
        for (int i = 0; i < clientCount; i++) {
            if (clients[i].getBalance() >= minBalance) {
                System.out.println(clients[i]);
                found++;
            }
        }
        if (found == 0) {
            System.out.println("Ничего не найдено.");
        }
    }

    public String topUp(int clientId, double amount) {
        Client c = findClientById(clientId);
        if (c == null) {
            return "Ошибка: клиент не найден.";
        }
        if (amount <= 0) {
            return "Ошибка: сумма должна быть больше нуля.";
        }
        c.deposit(amount);
        return String.format("Баланс пополнен. Текущий баланс: %.2f сом.", c.getBalance());
    }



    public String parkVehicle(int clientId) {
        Client c = findClientById(clientId);
        if (c == null) {
            return "Ошибка: клиент не найден.";
        }
        if (c.isParked()) {
            return "Ошибка: автомобиль клиента уже на парковке.";
        }
        if (activeCount >= MAX_ACTIVE) {
            return "Ошибка: массив талонов переполнен.";
        }
        ParkingSpot spot = findFreeSpotFor(c.getVehicle());
        if (spot == null) {
            return "Ошибка: нет свободных мест для типа \"" + c.getVehicle().getType() + "\".";
        }
        spot.park(c.getVehicle());
        c.setParked(true);
        Ticket t = new Ticket(nextTicketId, c, spot);
        nextTicketId++;
        activeTickets[activeCount] = t;
        activeCount++;
        return "Заезд оформлен. Талон №" + t.getId() + ", место №" + spot.getNumber() + ".";
    }

    public String exitVehicle(int clientId, int hours) {
        Client c = findClientById(clientId);
        if (c == null) {
            return "Ошибка: клиент не найден.";
        }
        if (!c.isParked()) {
            return "Ошибка: автомобиль клиента не на парковке.";
        }
        if (hours <= 0) {
            return "Ошибка: количество часов должно быть больше нуля.";
        }
        // ищем активный талон клиента
        int index = -1;
        for (int i = 0; i < activeCount; i++) {
            if (activeTickets[i].getClient().getId() == clientId) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            return "Ошибка: активный талон не найден.";
        }

        boolean useDiscount = c.getPoints() >= POINTS_FOR_DISCOUNT;
        double cost = c.getVehicle().calculateCost(hours, useDiscount);

        if (cost > c.getBalance()) {
            return String.format("Недостаточно средств: нужно %.2f сом, на балансе %.2f сом.",
                    cost, c.getBalance());
        }

        c.withdraw(cost);
        if (useDiscount) {
            c.spendPoints(POINTS_FOR_DISCOUNT);
        }
        int earned = (int) (cost / 10);
        c.addPoints(earned);
        totalRevenue += cost;

        Ticket t = activeTickets[index];
        t.close(hours, cost);
        t.getSpot().release();
        c.setParked(false);

   
        for (int i = index; i < activeCount - 1; i++) {
            activeTickets[i] = activeTickets[i + 1];
        }
        activeTickets[activeCount - 1] = null;
        activeCount--;

        if (historyCount >= MAX_HISTORY) {
            for (int i = 0; i < historyCount - 1; i++) {
                history[i] = history[i + 1];
            }
            historyCount--;
        }
        history[historyCount] = t;
        historyCount++;

        String msg = String.format("Выезд оформлен. Списано %.2f сом. Остаток: %.2f сом. Начислено баллов: %d.",
                cost, c.getBalance(), earned);
        if (useDiscount) {
            msg += " (применена скидка 10% за " + POINTS_FOR_DISCOUNT + " баллов)";
        }
        return msg;
    }



    public void printActiveTickets() {
        if (activeCount == 0) {
            System.out.println("Активных талонов нет.");
            return;
        }
        for (int i = 0; i < activeCount; i++) {
            Ticket t = activeTickets[i];
            System.out.println("Талон №" + t.getId() + " | " + t.getClient().getName()
                    + " | " + t.getClient().getVehicle() + " | место №" + t.getSpot().getNumber());
        }
    }

    public void printHistory() {
        if (historyCount == 0) {
            System.out.println("История пуста.");
            return;
        }
        for (int i = 0; i < historyCount; i++) {
            System.out.println(history[i]);
        }
    }

    // Фильтрация истории по минимальной цене
    public void filterHistoryByCost(double minCost) {
        int found = 0;
        for (int i = 0; i < historyCount; i++) {
            if (history[i].getCost() >= minCost) {
                System.out.println(history[i]);
                found++;
            }
        }
        if (found == 0) {
            System.out.println("Ничего не найдено.");
        }
    }

    public void printStatistics() {
        int free = 0;
        for (int i = 0; i < spotCount; i++) {
            if (spots[i].isFree()) {
                free++;
            }
        }
        System.out.println("Всего мест: " + spotCount + " (свободно: " + free + ", занято: " + (spotCount - free) + ")");
        System.out.println("Клиентов: " + clientCount);
        System.out.println("Завершённых парковок: " + historyCount);
        System.out.printf("Общая выручка: %.2f сом%n", totalRevenue);
    }

    public void printStatisticsShort() {
        int free = 0;
        for (int i = 0; i < spotCount; i++) {
            if (spots[i].isFree()) {
                free++;
            }
        }
        System.out.println("[Свободных мест: " + free + " из " + spotCount + " | Выручка: "
                + String.format("%.2f", totalRevenue) + " сом]");
    }
}
