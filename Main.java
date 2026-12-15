import java.util.Scanner;


public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot();
        boolean running = true;

        System.out.println("=== Parking Management System ===");

        while (running) {
            printMenu();
            int choice = readInt("Ваш выбор: ", 0, 14);

            switch (choice) {
                case 1:
                    lot.printAllSpots();
                    break;
                case 2:
                    int size = readInt("Размер места (1 - малое, 2 - среднее, 3 - большое): ", 1, 3);
                    System.out.println(lot.addSpot(size));
                    break;
                case 3:
                    int num = readInt("Номер места для удаления: ", 1, 100000);
                    System.out.println(lot.removeSpot(num));
                    break;
                case 4:
                    registerClient(lot);
                    break;
                case 5:
                    lot.printAllClients();
                    break;
                case 6:
                    searchClient(lot);
                    break;
                case 7:
                    int id = readInt("ID клиента: ", 1, 100000);
                    double amount = readDouble("Сумма пополнения: ");
                    System.out.println(lot.topUp(id, amount));
                    break;
                case 8:
                    int parkId = readInt("ID клиента: ", 1, 100000);
                    System.out.println(lot.parkVehicle(parkId));
                    break;
                case 9:
                    int exitId = readInt("ID клиента: ", 1, 100000);
                    int hours = readInt("Сколько часов был на парковке: ", 1, 1000);
                    System.out.println(lot.exitVehicle(exitId, hours));
                    break;
                case 10:
                    int status = readInt("Статус (0 - все, 1 - свободные, 2 - занятые): ", 0, 2);
                    int sz = readInt("Размер (0 - любой, 1 - малое, 2 - среднее, 3 - большое): ", 0, 3);
                    lot.filterSpots(status, sz);
                    break;
                case 11:
                    double minBalance = readDouble("Минимальный баланс: ");
                    lot.filterClientsByBalance(minBalance);
                    break;
                case 12:
                    lot.printActiveTickets();
                    System.out.println("--- История ---");
                    lot.printHistory();
                    break;
                case 13:
                    double minCost = readDouble("Минимальная стоимость парковки: ");
                    lot.filterHistoryByCost(minCost);
                    break;
                case 14:
                    int delId = readInt("ID клиента для удаления: ", 1, 100000);
                    System.out.println(lot.removeClient(delId));
                    break;
                case 0:
                    running = false;
                    System.out.println("До свидания!");
                    break;
                default:
                    System.out.println("Неверный пункт меню.");
            }
            if (running) {
                lot.printStatisticsShort();
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("---------------- МЕНЮ ----------------");
        System.out.println(" 1. Показать все места");
        System.out.println(" 2. Добавить место");
        System.out.println(" 3. Удалить место");
        System.out.println(" 4. Зарегистрировать клиента");
        System.out.println(" 5. Показать всех клиентов");
        System.out.println(" 6. Найти клиента (по ID / номеру авто)");
        System.out.println(" 7. Пополнить баланс");
        System.out.println(" 8. Заезд (припарковать авто)");
        System.out.println(" 9. Выезд и оплата");
        System.out.println("10. Фильтр мест (статус / размер)");
        System.out.println("11. Фильтр клиентов по балансу");
        System.out.println("12. Талоны и история");
        System.out.println("13. Фильтр истории по цене");
        System.out.println("14. Удалить клиента");
        System.out.println(" 0. Выход");
        System.out.println("--------------------------------------");
    }

    private static void registerClient(ParkingLot lot) {
        System.out.print("Имя клиента: ");
        String name = scanner.nextLine();
        System.out.print("Телефон: ");
        String phone = scanner.nextLine();
        int type = readInt("Тип транспорта (1 - легковой, 2 - мотоцикл, 3 - грузовик): ", 1, 3);
        System.out.print("Номер авто: ");
        String plate = scanner.nextLine();
        System.out.print("Марка: ");
        String brand = scanner.nextLine();
        System.out.println(lot.registerClient(name, phone, type, plate, brand));
    }

    private static void searchClient(ParkingLot lot) {
        int mode = readInt("Искать по: 1 - ID, 2 - номеру авто: ", 1, 2);
        Client c;
        if (mode == 1) {
            int id = readInt("ID: ", 1, 100000);
            c = lot.findClientById(id);
        } else {
            System.out.print("Номер авто: ");
            c = lot.findClientByPlate(scanner.nextLine());
        }
        if (c == null) {
            System.out.println("Клиент не найден.");
        } else {
            System.out.println(c);
        }
    }


    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.matches("-?\\d{1,9}")) {
                System.out.println("Ошибка: введите целое число.");
                continue;
            }
            int value = Integer.parseInt(line);
            if (value < min || value > max) {
                System.out.println("Ошибка: число должно быть от " + min + " до " + max + ".");
                continue;
            }
            return value;
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().replace(',', '.');
            if (!line.matches("-?\\d{1,9}(\\.\\d{1,2})?")) {
                System.out.println("Ошибка: введите число (например 150 или 150.50).");
                continue;
            }
            double value = Double.parseDouble(line);
            if (value < 0) {
                System.out.println("Ошибка: число не может быть отрицательным.");
                continue;
            }
            return value;
        }
    }
}
