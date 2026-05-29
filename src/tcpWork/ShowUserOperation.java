package tcpWork;

public class ShowUserOperation extends CardOperation {
    private static final long serialVersionUID = 1L;
    private String serNum;

    public ShowUserOperation(String serNum) {
        this.serNum = serNum;
    }

    public String getSerNum() { return serNum; }
}
