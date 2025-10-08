public class Clothing extends Product {
    public Clothing(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void displayInfo() {
        System.out.println("Clothing: " + name + " (ID Produk: "+ id +")" + " - Rp" + price);
    }
}