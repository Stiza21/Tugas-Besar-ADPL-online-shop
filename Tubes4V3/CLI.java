import java.util.Scanner;

public class CLI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mode;
        boolean runCLI = true;
        // ProductFactory factory = new ProductFactory();
        Cart cart = new Cart();
        Order order = new Order(cart);

        // Karena gua gangerti cara pake class kategori jd gua buat kaya gini dulu. sama
        // sry gua taro dulu listnya di class CLI
        // ProductManager manager = new ProductManager();
        // manager.addProduct(factory.createProduct("electronics", "E001", "Laptop",
        // 15000.0));
        // manager.addProduct(factory.createProduct("clothing", "C001", "Jacket",
        // 25000.0));
        // manager.addProduct(factory.createProduct("electronics", "E002", "Smartphone",
        // 10000.0));
        // ProductFactory electronicsFactory = new ElectronicsFactory();
        // ProductFactory clothingFactory = new ClothingFactory();

        // Product laptop = electronicsFactory.createProduct("E001", "Laptop", 15000.0);
        // Product smartphone = electronicsFactory.createProduct("E002", "Smartphone",
        // 10000.0);
        // Product jacket = clothingFactory.createProduct("C001", "Jacket", 25000.0);

        // ProductManager manager = new ProductManager();
        // manager.addProduct(laptop);
        // manager.addProduct(smartphone);
        // manager.addProduct(jacket);

        ProductManager manager = new ProductManager();

        manager.addProduct(new ProductCreatorBuilder()
                .withId("E001")
                .withName("Susa Tuf 14")
                .withPrice(9000000)
                .ofType("electronics")
                .build());
        manager.addProduct(new ProductCreatorBuilder()
                .withId("E002")
                .withName("Samsing X25")
                .withPrice(10000000)
                .ofType("electronics")
                .build());
        manager.addProduct(new ProductCreatorBuilder()
                .withId("C001")
                .withName("TShirt - Luis Beton")
                .withPrice(100000000)
                .ofType("clothing")
                .build());

        while (runCLI) {
            do {
                System.out.println("\nLogin Sebagai:");
                System.out.println("1. Pembeli");
                System.out.println("2. Admin");
                System.out.println("3. Close Menu");
                System.out.print("Pilih: ");
                mode = sc.nextInt();
                if (mode == 3) {
                    runCLI = false;
                }
            } while (mode != 1 && mode != 2);

            if (mode == 1) {
                int buyerOption;
                do {
                    System.out.println("\nTampilan Menu:");
                    System.out.println("1. Lihat Produk");
                    System.out.println("2. Masukkan Produk ke Keranjang");
                    System.out.println("3. Lihat Keranjang");
                    System.out.println("4. Hapus Produk dari Keranjang");
                    System.out.println("5. Checkout & Bayar");
                    System.out.println("6. Cek Status Pesanan");
                    System.out.println("0. Keluar");
                    System.out.print("Pilih: ");
                    buyerOption = sc.nextInt();

                    sc.nextLine();

                    switch (buyerOption) {
                        case 1:
                            manager.displayProducts();
                            break;
                        case 2:
                            System.out.print("Masukkan ID produk yang ingin dibeli: ");
                            String id = sc.nextLine();
                            Product selected = manager.getProductById(id);

                            if (selected != null) {
                                CartCommand addCmd = new AddProductCommand(cart, selected, manager);
                                // addCmd.execute();
                                CartInvoker invoker = new CartInvoker();
                                invoker.setCommand(addCmd);
                                invoker.runCommand();
                                System.out.println(selected.getName() + " ditambahkan ke keranjang.");
                            } else {
                                System.out.println("Produk tidak ditemukan.");
                            }
                            break;

                        case 3:
                            cart.viewCart();
                            break;
                        case 4:
                            System.out.print("Masukkan ID produk yang ingin dihapus dari keranjang: ");
                            String removeId = sc.nextLine();
                            Product toRemove = null;
                            for (Product p : cart.getItems()) {
                                if (p.getId().equals(removeId)) {
                                    toRemove = p;
                                    break;
                                }
                            }

                            if (toRemove != null) {
                                CartCommand removeCmd = new RemoveProductCommand(cart, toRemove, manager);
                                CartInvoker invoker = new CartInvoker();
                                invoker.setCommand(removeCmd);
                                invoker.runCommand();
                                System.out.println(toRemove.getName() + " dihapus dari keranjang.");
                            } else {
                                System.out.println("Produk tidak ditemukan di keranjang.");
                            }
                            break;

                        case 5:
                            System.out.println("Pilih metode pembayaran: qris, gopay, credit");
                            String method = sc.nextLine();
                            PaymentMethod payment;
                            switch (method.toLowerCase()) {
                                case "qris":
                                    payment = new QrisAdapter(new Qris());
                                    break;
                                case "gopay":
                                    payment = new GopayAdapter(new GoPay());
                                    break;
                                case "credit":
                                    payment = new CreditCardAdapter(new CreditCard());
                                    break;
                                default:
                                    System.out.println("Metode tidak dikenali.");
                                    continue;
                            }
                            order.setPayment(payment);
                            order.checkout();
                            break;
                        case 6:
                            order.printStatus();

                            if (order.getStatus() instanceof DikirimState) {
                                System.out.println("Pilihan:");
                                System.out.println("1. Terima Pesanan");
                                System.out.print("Pilih (0 untuk kembali): ");
                                int pilihan = sc.nextInt();
                                if (pilihan == 1) {
                                    order.terima();
                                } else if (pilihan != 0) {
                                    System.out.println("Pilihan tidak valid.");
                                }
                            } else {
                                System.out.println("Belum dapat menerima pesanan. Status belum 'Dikirim'.");
                            }
                            break;

                        case 0:
                            System.out.println("Keluar dari menu pembeli.");
                            break;
                        default:
                            System.out.println("Pilihan tidak valid.");
                    }
                } while (buyerOption != 0);

            } else if (mode == 2) {
                int adminOption;
                do {
                    System.out.println("\nMenu Admin:");
                    System.out.println("1. Tambah Produk");
                    System.out.println("2. Hapus Produk");
                    System.out.println("3. Edit Harga Produk");
                    System.out.println("4. Kirim Produk");
                    System.out.println("0. Keluar");
                    System.out.print("Pilih: ");
                    adminOption = sc.nextInt();
                    sc.nextLine();

                    switch (adminOption) {
                        case 1:
                            System.out.print("ID produk: ");
                            String id = sc.nextLine();
                            System.out.print("Nama produk: ");
                            String name = sc.nextLine();
                            System.out.print("Harga: ");
                            double price = sc.nextDouble();
                            sc.nextLine();
                            System.out.print("Tipe (electronics/clothing): ");
                            String type = sc.nextLine();
                            ProductFactory productFactory = getFactoryByType(type);

                            if (productFactory != null) {
                                manager.addProduct(new ProductCreatorBuilder()
                                        .withId(id)
                                        .withName(name)
                                        .withPrice(price)
                                        .ofType(type)
                                        .build());
                                System.out.println("Produk berhasil ditambahkan.");
                            }

                            break;
                        case 2:
                            System.out.print("ID produk yang ingin dihapus: ");
                            String delId = sc.nextLine();
                            Product toRemove = manager.getProductById(delId);
                            if (toRemove != null) {
                                manager.removeProduct(toRemove);
                                System.out.println("Produk dihapus.");
                            } else {
                                System.out.println("Produk tidak ditemukan.");
                            }
                            break;
                        case 3:
                            System.out.print("ID produk yang ingin diedit: ");
                            String editId = sc.nextLine();
                            Product toEdit = manager.getProductById(editId);
                            if (toEdit != null) {
                                System.out.print("Harga baru: ");
                                double newPrice = sc.nextDouble();
                                toEdit.setPrice(newPrice);
                                System.out.println("Harga diperbarui.");
                            } else {
                                System.out.println("Produk tidak ditemukan.");
                            }
                            break;
                        case 4:
                            order.kirim();
                            break;
                        case 0:
                            System.out.println("Keluar dari menu admin.");
                            break;
                        default:
                            System.out.println("Pilihan tidak valid.");
                    }
                } while (adminOption != 0);
            }
        }
        sc.close();
    }

    public static ProductFactory getFactoryByType(String type) {
        switch (type.toLowerCase()) {
            case "electronics":
                return new ElectronicsFactory();
            case "clothing":
                return new ClothingFactory();
            default:
                return null;
        }
    }
}
