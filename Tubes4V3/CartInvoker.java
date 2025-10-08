public class CartInvoker {
    private CartCommand command;

    // Mengubah aksesibilitas menjadi protected karena mungkin digunakan oleh kelas turunan.
    protected void setCommand(CartCommand command) {
        this.command = command;
    }

    // Mengubah aksesibilitas menjadi public karena dipanggil dari CLI.
    public void runCommand() {
        if (command != null) {
            command.execute();
        }
    }
}