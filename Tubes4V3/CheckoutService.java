public class CheckoutService {
    // Mengubah aksesibilitas menjadi public karena dipanggil dari CLI.
    public void processPayment(PaymentMethod method, double totalAmount) {
        System.out.println("Memproses pembayaran sebesar Rp" + totalAmount);
        method.pay(totalAmount);
    }
}