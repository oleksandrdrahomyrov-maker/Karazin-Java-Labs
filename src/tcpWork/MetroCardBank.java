package tcpWork;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MetroCardBank implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<MetroCard> store;

    // Конструктор створює порожнє сховище
    public MetroCardBank() {
        this.store = new ArrayList<>();
    }

    // Пошук картки за серійним номером (повертає індекс або -1)
    public synchronized int findMetroCard(String serNum) {
        for (int i = 0; i < store.size(); i++) {
            if (store.get(i).getSerNum().equals(serNum)) {
                return i;
            }
        }
        return -1;
    }

    // Кількість зареєстрованих карток
    public synchronized int numCards() {
        return store.size();
    }

    // Додавання нової картки
    public synchronized void addCard(MetroCard newCard) {
        store.add(newCard);
    }

    // Видалення картки за серійним номером
    public synchronized boolean removeCard(String serNum) {
        int index = findMetroCard(serNum);
        if (index >= 0) {
            store.remove(index);
            return true;
        }
        return false;
    }

    // Поповнення рахунку
    public synchronized boolean addMoney(String serNum, double money) {
        int index = findMetroCard(serNum);
        if (index >= 0 && money > 0) {
            MetroCard card = store.get(index);
            card.setBalance(card.getBalance() + money);
            return true;
        }
        return false;
    }

    // Оплата поїздки
    public synchronized boolean getMoney(String serNum, double money) {
        int index = findMetroCard(serNum);
        if (index >= 0 && money > 0) {
            MetroCard card = store.get(index);
            if (card.getBalance() >= money) {
                card.setBalance(card.getBalance() - money);
                return true;
            }
        }
        return false;
    }

    // геттер та сеттер для сховища
    public synchronized List<MetroCard> getStore() {
        return store;
    }

    public synchronized void setStore(List<MetroCard> store) {
        this.store = store;
    }

    public synchronized String toString() {
        StringBuilder buf = new StringBuilder("Список карток метро:");
        for (MetroCard c : store) {
            buf.append("\n\n").append(c);
        }
        return buf.toString();
    }
}
