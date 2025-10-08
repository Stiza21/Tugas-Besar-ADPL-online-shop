public abstract class Product {
    protected String id;       // ➕ Tambahan: ID produk
    protected String name;
    protected double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    protected String getId() {
        return id;
    }

    protected String getName() {
        return name;
    }

    protected double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price; // ➕ Supaya admin bisa ubah harga
    }

    public abstract void displayInfo();
}
