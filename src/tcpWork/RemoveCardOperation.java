package tcpWork;

public class RemoveCardOperation extends CardOperation {
    private static final long serialVersionUID = 1L;
    private String serNum;

    public RemoveCardOperation(String serNum) {
        this.serNum = serNum;
    }

    public String getSerNum() { return serNum; }
}
