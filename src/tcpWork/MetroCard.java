package tcpWork;

import java.io.Serializable;

public class MetroCard implements Serializable {
    private static final long serialVersionUID = 1L;

    private String serNum;
    private User usr;
    private String colledge;
    private double balance;

    public MetroCard() {}

    public MetroCard(String serNum, User usr, String colledge, double balance) {
        this.serNum = serNum;
        this.usr = usr;
        this.colledge = colledge;
        this.balance = balance;
    }

    // геттери та сеттери
    public String getSerNum() { return serNum; }
    public void setSerNum(String serNum) { this.serNum = serNum; }

    public User getUsr() { return usr; }
    public void setUsr(User usr) { this.usr = usr; }

    public String getColledge() { return colledge; }
    public void setColledge(String colledge) { this.colledge = colledge; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public String toString() {
        return "Картка №: " + serNum + "\nКористувач: " + usr + "\nВНЗ: " + colledge + "\nБаланс: " + balance + " грн.";
    }
}
