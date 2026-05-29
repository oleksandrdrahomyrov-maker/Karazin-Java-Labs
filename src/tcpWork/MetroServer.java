package tcpWork;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class MetroServer {
    private static final int PORT = 7891;

    public static void main(String[] args) {
        MetroCardBank bank = new MetroCardBank();
        System.out.println("МЕТРО СЕРВЕР ЗАПУЩЕНО");
        System.out.println("Очікування підключень на порті " + PORT + "...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Нове підключення від: " + clientSocket.getInetAddress());

                // Створюємо та запускаємо окремий потік для клієнта
                ClientHandler handler = new ClientHandler(clientSocket, bank);
                handler.start();
            }
        } catch (IOException e) {
            System.err.println("Помилка роботи сервера: " + e.getMessage());
        }
    }
}
