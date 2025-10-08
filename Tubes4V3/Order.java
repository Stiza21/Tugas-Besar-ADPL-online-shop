public class Order {
    private Cart cart;
    private PaymentMethod payment;
    private OrderStatusContext status = new OrderStatusContext(); 

    public Order(Cart cart) {
        this.cart = cart;
        this.status = new OrderStatusContext();
        status.addObserver(new UserObserver());  
    }

    protected void addObserver(OrderObserver observer) {
        status.addObserver(observer);
    }

    protected void setPayment(PaymentMethod payment) {
        this.payment = payment;
    }

    public void checkout() {
        if (payment == null) {
            System.out.println("Metode pembayaran belum dipilih!");
            return;
        }

        System.out.println("\nMemproses pembayaran...");
        payment.pay(cart.getTotalPrice());
        status.bayar(); // langsung pindah state
        System.out.println("Checkout selesai.");
    }

    public void kirim() {
        status.kirim();
    }

    protected void terima() {
        status.terima();
    }

    public void printStatus() {
        status.printStatus();
    }

    protected OrderContext getStatus() {
        return status.getCurrentState();
    }
}
