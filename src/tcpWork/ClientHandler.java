package tcpWork;
import java.io.*;
import java.net.Socket;

public class ClientHandler extends Thread {
    private Socket socket;
    private MetroCardBank bank;
    private ObjectInputStream ois;
    private ObjectOutputStream oos;

    public ClientHandler(Socket socket, MetroCardBank bank) {
        this.socket = socket;
        this.bank = bank;
        try {
            this.oos = new ObjectOutputStream(socket.getOutputStream());
            this.ois = new ObjectInputStream(socket.getInputStream());
        } catch (IOException e) {
            System.err.println("Помилка ініціалізації потоків: " + e.getMessage());
        }
    }

    public void run() {
        try {
            while (true) {
                // Читаємо об'єкт операції від клієнта
                Object operation = ois.readObject();

                if (operation instanceof StopOperation) {
                    oos.writeObject("З'єднання завершено за запитом клієнта.");
                    oos.flush();
                    break;
                }

                String response = processOperation(operation);
                oos.writeObject(response);
                oos.flush();
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Клієнт відключився: " + socket.getInetAddress());
        } finally {
            cleanUp();
        }
    }

    private String processOperation(Object op) {
        if (op instanceof AddMetroCardOperation) {
            MetroCard card = ((AddMetroCardOperation) op).getCrd();
            bank.addCard(card);
            return "Картка №" + card.getSerNum() + " успішно зареєстрована.";
        }

        if (op instanceof AddMoneyOperation) {
            AddMoneyOperation amo = (AddMoneyOperation) op;
            boolean success = bank.addMoney(amo.getSerNum(), amo.getMoney());
            return success ? "Рахунок поповнено. Поточний баланс оновлено." : "Помилка: картку не знайдено.";
        }

        if (op instanceof PayMoneyOperation) {
            PayMoneyOperation pmo = (PayMoneyOperation) op;
            boolean success = bank.getMoney(pmo.getSerNum(), pmo.getMoney());
            return success ? "Оплата успішна. Приємної поїздки!" : "Помилка: недостатньо коштів або картку не знайдено.";
        }

        if (op instanceof ShowBalanceOperation) {
            ShowBalanceOperation sbo = (ShowBalanceOperation) op;
            int idx = bank.findMetroCard(sbo.getSerNum());
            if (idx >= 0) {
                return "Баланс картки №" + sbo.getSerNum() + " становить: " + bank.getStore().get(idx).getBalance() + " грн.";
            }
            return "Помилка: картку не знайдено.";
        }

        if (op instanceof RemoveCardOperation) {
            RemoveCardOperation rco = (RemoveCardOperation) op;
            boolean success = bank.removeCard(rco.getSerNum());
            return success ? "Картку №" + rco.getSerNum() + " видалено з системи." : "Помилка: картку не знайдено.";
        }

        // Обробка нової кастомної команди
        if (op instanceof ShowUserOperation) {
            ShowUserOperation suo = (ShowUserOperation) op;
            int idx = bank.findMetroCard(suo.getSerNum());
            if (idx >= 0) {
                return "Дані користувача для картки №" + suo.getSerNum() + ":\n" + bank.getStore().get(idx).getUsr();
            }
            return "Помилка: картку для цього користувача не знайдено.";
        }

        return "Невідома операція.";
    }

    private void cleanUp() {
        try {
            if (ois != null) ois.close();
            if (oos != null) oos.close();
            if (socket != null) socket.close();
            System.out.println("Ресурси для клієнта очищено.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
