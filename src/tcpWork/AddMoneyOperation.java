package tcpWork;

public class AddMoneyOperation extends CardOperation {
    private static final long serialVersionUID = 1L;
    private String serNum;
    private double money;

    public AddMoneyOperation(String serNum, double money) {
        this.serNum = serNum;
        this.money = money;
    }

    public String getSerNum() { return serNum; }
    public double getMoney() { return money; }
}
