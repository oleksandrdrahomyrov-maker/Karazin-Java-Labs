package tcpWork;

public class AddMetroCardOperation extends CardOperation {
    private static final long serialVersionUID = 1L;
    private MetroCard crd;

    public AddMetroCardOperation() {
        this.crd = new MetroCard();
    }

    public AddMetroCardOperation(MetroCard crd) {
        this.crd = crd;
    }

    public MetroCard getCrd() { return crd; }
    public void setCrd(MetroCard crd) { this.crd = crd; }
}
