public class Fine {
    private final String reason;
    private final int amountCents;
    private boolean paid;
    Fine(String reason, int amountCents) {
        if (amountCents <= 0) throw new IllegalArgumentException("Fine must be positive");
        this.reason = reason; this.amountCents = amountCents;
    }
    public String getReason() { return reason; }
    public int getAmountCents() { return amountCents; }
    public boolean isPaid() { return paid; }
    void markPaid() { paid = true; }
}
