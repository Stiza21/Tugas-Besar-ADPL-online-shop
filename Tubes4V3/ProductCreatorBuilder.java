public class ProductCreatorBuilder {
    private String id;
    private String name;
    private double price;
    private String productType; 

    public ProductCreatorBuilder withId(String id) {
        this.id = id;
        return this;
    }

    public ProductCreatorBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public ProductCreatorBuilder withPrice(double price) {
        this.price = price;
        return this;
    }

    public ProductCreatorBuilder ofType(String productType) {
        this.productType = productType;
        return this;
    }

    private ProductFactory getFactoryForType(String type) {
        switch (type.toLowerCase()) {
            case "electronics": return new ElectronicsFactory();
            case "clothing": return new ClothingFactory();
            default: return null;
        }
    }

    public Product build() {
        if (id == null || name == null || price <= 0 || productType == null) {
            throw new IllegalStateException("ID, nama, harga, dan tipe produk harus diatur sebelum membangun.");
        }

        ProductFactory factory = getFactoryForType(this.productType);
        if (factory == null) {
            throw new IllegalArgumentException("Tipe produk tidak valid: " + this.productType);
        }

        return factory.createProduct(id, name, price);
    }
}