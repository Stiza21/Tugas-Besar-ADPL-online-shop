public class Electronics extends Product {
     public Electronics(String id, String name, double price) {
        super(id, name, price); // ✅ sesuai dengan konstruktor baru
    }

    @Override
    public void displayInfo() {
        System.out.println("Electronics: " + name + " (ID Produk: "+ id +")" +" - Rp" + price);
    }
}
