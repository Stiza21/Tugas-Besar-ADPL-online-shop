public class GopayAdapter implements PaymentMethod {
    private GoPay gopay;

    public GopayAdapter(GoPay gopay) {
        this.gopay = gopay;
    }

    @Override
    public void pay(double amount) {
        gopay.processGopay(amount);
    }
}