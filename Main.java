//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MejaPesanan meja = new MejaPesanan();

        // Membuat objek thread
        Barista barista = new Barista(meja);
        Thread threadPelayan = new Thread(new Pelayan(meja), "Thread-Pelayan");

        System.out.println("=== SISTEM KANTIN DIMULAI ===\n");

        // Memulai thread
        barista.start();
        threadPelayan.start();

        try {
            // Main thread menunggu Barista dan Pelayan selesai
            barista.join();
            threadPelayan.join();
        } catch (InterruptedException e) {
            System.out.println("Sistem utama terinterupsi.");
        }

        // Baris ini hanya muncul setelah barista.join() dan pelayan.join() selesai
        System.out.println("\n=== SEMUA PROSES SELESAI. KANTIN TUTUP ===");
    }
}