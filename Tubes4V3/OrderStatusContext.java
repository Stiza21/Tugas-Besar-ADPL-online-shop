import java.util.ArrayList;
import java.util.List;

interface OrderContext {
    void bayar(OrderStatusContext context);
    void kirim(OrderStatusContext context);
    void terima(OrderStatusContext context);
    void printStatus();
}


class BaruState implements OrderContext {
    @Override
    public void bayar(OrderStatusContext context) {
        context.setState(new DibayarState());
    }

    @Override
    public void kirim(OrderStatusContext context) {
        System.out.println("Pesanan belum dibayar. Tidak bisa dikirim.");
    }

    @Override
    public void terima(OrderStatusContext context) {
        System.out.println("Pesanan belum dikirim. Tidak bisa diterima.");
    }

    @Override
    public void printStatus() {
        System.out.println("Status: Baru - Menunggu pembayaran.");
    }
}

class DibayarState implements OrderContext {
    @Override
    public void bayar(OrderStatusContext context) {
        System.out.println("Pesanan sudah dibayar.");
    }

    @Override
    public void kirim(OrderStatusContext context) {
        context.setState(new DikirimState());
    }

    @Override
    public void terima(OrderStatusContext context) {
        System.out.println("Pesanan belum dikirim.");
    }

    @Override
    public void printStatus() {
        System.out.println("Status: Dibayar - Menunggu pengiriman.");
    }
}

class DikirimState implements OrderContext {
    @Override
    public void bayar(OrderStatusContext context) {
        System.out.println("Pesanan sudah dibayar.");
    }

    @Override
    public void kirim(OrderStatusContext context) {
        System.out.println("Pesanan sedang dalam perjalanan.");
    }

    @Override
    public void terima(OrderStatusContext context) {
        context.setState(new SelesaiState());
    }

    @Override
    public void printStatus() {
        System.out.println("Status: Dikirim - Barang dalam perjalanan.");
    }
}
class SelesaiState implements OrderContext {
    @Override
    public void bayar(OrderStatusContext context) {
        System.out.println("Pesanan sudah selesai.");
    }

    @Override
    public void kirim(OrderStatusContext context) {
        System.out.println("Pesanan sudah selesai.");
    }

    @Override
    public void terima(OrderStatusContext context) {
        System.out.println("Pesanan sudah selesai.");
    }

    @Override
    public void printStatus() {
        System.out.println("Status: Selesai - Pesanan diterima.");
    }
}

public class OrderStatusContext {
    private OrderContext currentState;
    private List<OrderObserver> observers = new ArrayList<>();

    public OrderStatusContext() {
        this.currentState = new BaruState(); 
    }

    protected void setState(OrderContext state) {
        this.currentState = state;
        notifyObservers(); 
    }

    public void bayar() {
        currentState.bayar(this);
    }

    public void kirim() {
        currentState.kirim(this);
    }

    public void terima() {
        currentState.terima(this);
    }

    public void printStatus() {
        currentState.printStatus();
    }

    // Observer methods
    protected void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers() {
        for (OrderObserver observer : observers) {
            observer.update(currentState);
        }
    }

    protected OrderContext getCurrentState() {
        return currentState;
    }
}