public class QrisAdapter implements PaymentMethod {
    private Qris qris;

    public QrisAdapter(Qris qris) {
        this.qris = qris;
    }

    @Override
    public void pay(double amount) {
        qris.processQris(amount);
    }
}