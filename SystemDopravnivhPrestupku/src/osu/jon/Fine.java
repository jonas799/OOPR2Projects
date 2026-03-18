package osu.jon;

public class Fine {
    private String offense;
    private Police issuedBy;
    private int fineToPay;

    public Fine(String offense, Police issuedBy, int fineToPay) {
        this.offense = offense;
        this.issuedBy = issuedBy;
        this.fineToPay = fineToPay;
    }

    public int getFineToPay() {
        return fineToPay;
    }

    public String getOffense() {
        return offense;
    }
}
