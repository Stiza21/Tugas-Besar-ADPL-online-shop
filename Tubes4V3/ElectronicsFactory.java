public class ElectronicsFactory extends ProductFactory {
    @Override
    public Product createProduct(String id, String name, double price) {
        return new Electronics(id, name, price);
    }
}
