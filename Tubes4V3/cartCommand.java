interface CartCommand {
    void execute();
}
class AddProductCommand implements CartCommand {
    private Cart cart;
    private Product product;
    private ProductManager manager;

    public AddProductCommand(Cart cart, Product product, ProductManager manager) {
        this.cart = cart;
        this.product = product;
        this.manager = manager;
    }

    // Tetap public karena merupakan implementasi dari interface.
    public void execute() {
        cart.getItems().add(product);       // akses langsung list
        manager.removeProduct(product);     // hapus dari stok
    }
}

class RemoveProductCommand implements CartCommand {
    private Cart cart;
    private Product product;
    private ProductManager manager;

    public RemoveProductCommand(Cart cart, Product product, ProductManager manager) {
        this.cart = cart;
        this.product = product;
        this.manager = manager;
    }

    // Tetap public karena merupakan implementasi dari interface.
    public void execute() {
        cart.getItems().remove(product);    // hapus dari keranjang
        manager.addProduct(product);        // balikin ke stok
    }
}