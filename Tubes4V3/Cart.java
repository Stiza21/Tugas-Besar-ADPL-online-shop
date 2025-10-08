import java.util.ArrayList;
import java.util.List;

public class Cart {
    List<Product> items = new ArrayList<>();

    // Mengubah aksesibilitas menjadi protected karena Cart mungkin diwarisi.
    protected List<Product> getItems() {
        return items;
    }

    // Mengubah aksesibilitas menjadi protected.
    protected double getTotalPrice() {
        return items.stream().mapToDouble(Product::getPrice).sum();
    }

    // Mengubah aksesibilitas menjadi public karena dipanggil dari CLI.
    public void viewCart() {
        System.out.println("Isi Keranjang");
        for (Product p : items) {
            System.out.println(p.getName() + " - Rp" + p.getPrice());
        }
    }
}