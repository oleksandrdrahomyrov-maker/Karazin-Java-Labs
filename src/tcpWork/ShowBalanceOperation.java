package tcpWork;

public class ShowBalanceOperation extends CardOperation {
    private static final long serialVersionUID = 1L;
    private String serNum;

    public ShowBalanceOperation(String serNum) {
        this.serNum = serNum;
    }

    public String getSerNum() { return serNum; }
}
