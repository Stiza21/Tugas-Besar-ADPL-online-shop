public class ClothingFactory extends ProductFactory {
    @Override
    public Product createProduct(String id, String name, double price) {
        return new Clothing(id, name, price);
    }
}

