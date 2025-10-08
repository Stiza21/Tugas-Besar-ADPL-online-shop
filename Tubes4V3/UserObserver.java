public class UserObserver implements OrderObserver {
    
    @Override
    public void update(OrderContext state) {
        System.out.println("[Notifikasi]" );
        state.printStatus();
    }
}

