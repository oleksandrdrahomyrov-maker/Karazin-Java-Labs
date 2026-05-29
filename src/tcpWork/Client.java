package tcpWork;

import java.io.*;
import java.net.Socket;

public class Client {
    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 7891;

    public static void main(String[] args) {
        System.out.println("=== МЕТРО КЛІЄНТ ЗАПУЩЕНО ===");

        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
             ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream ois = new ObjectInputStream(socket.getInputStream())) {

            System.out.println("Успішно підключено до сервера: " + SERVER_HOST + ":" + SERVER_PORT);

            // Створюємо тестові дані (Користувач та Картка)
            User testUser = new User("Олексій", "Коваленко", "Чоловіча", "15.08.2004");
            MetroCard newCard = new MetroCard("MC-9944", testUser, "ХНУ ім. В.Н. Каразіна", 0.0);

            // Відправляємо команду на реєстрацію картки
            System.out.println("\n--- Надсилання запиту: Реєстрація картки ---");
            oos.writeObject(new AddMetroCardOperation(newCard));
            oos.flush();
            System.out.println("Відповідь сервера: " + ois.readObject());

            // Поповнюємо баланс картки на 100 грн
            System.out.println("\n--- Надсилання запиту: Поповнення балансу ---");
            oos.writeObject(new AddMoneyOperation("MC-9944", 100.0));
            oos.flush();
            System.out.println("Відповідь сервера: " + ois.readObject());

            // Перевіряємо поточний баланс
            System.out.println("\n--- Надсилання запиту: Перевірка балансу ---");
            oos.writeObject(new ShowBalanceOperation("MC-9944"));
            oos.flush();
            System.out.println("Відповідь сервера: " + ois.readObject());

            // Отримання даних користувача за номером картки
            System.out.println("\n--- Надсилання запиту: Отримання даних користувача (Кастомна команда) ---");
            oos.writeObject(new ShowUserOperation("MC-9944"));
            oos.flush();
            System.out.println("Відповідь сервера:\n" + ois.readObject());

            // Оплачуємо поїздку (наприклад, знімаємо 8.0 грн за метро)
            System.out.println("\n--- Надсилання запиту: Оплата поїздки ---");
            oos.writeObject(new PayMoneyOperation("MC-9944", 8.0));
            oos.flush();
            System.out.println("Відповідь сервера: " + ois.readObject());

            // Перевіряємо баланс після оплати
            System.out.println("\n--- Надсилання запиту: Перевірка балансу після поїздки ---");
            oos.writeObject(new ShowBalanceOperation("MC-9944"));
            oos.flush();
            System.out.println("Відповідь сервера: " + ois.readObject());

            // Надсилаємо команду завершення сесії
            System.out.println("\n--- Надсилання запиту: Зупинка сесії ---");
            oos.writeObject(new StopOperation());
            oos.flush();
            System.out.println("Відповідь сервера: " + ois.readObject());

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Помилка роботи клієнта: " + e.getMessage());
        }
    }
}
