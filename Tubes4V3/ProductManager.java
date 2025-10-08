
import java.util.ArrayList;
import java.util.List;

public class ProductManager {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(String name) {
        products.removeIf(p -> p.getName().equalsIgnoreCase(name));
        System.out.println("Produk " + name + " telah dihapus.");
    }

    protected Product getProductByName(String name) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(name)) {
                return product;
            }
        }
        return null;
    }

    public void displayProducts() {
        System.out.println("\n--- Daftar Produk ---");
        for (Product product : products) {
            product.displayInfo();
        }
    }

    protected void removeProduct(Product product) {
        products.remove(product);
    }

    public Product getProductById(String id) {
        for (Product p : products) {
            if (p.getId().equals(id))
                return p;
        }
        return null;
    }
}
