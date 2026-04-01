class Barista extends Thread {
    private MejaPesanan meja;

    public Barista(MejaPesanan meja) {
        super("Thread-Barista"); // Memberi nama thread
        this.meja = meja;
    }

    @Override
    public void run() { // Method wajib di-override
        String[] daftarKopi = {"Kopi Susu", "Americano", "Latte"};
        for (String k : daftarKopi) {
            meja.taruhKopi(k);
            try {
                Thread.sleep(1000); // Simulasi waktu menyeduh 1 detik [cite: 120]
            } catch (InterruptedException e) {
                System.out.println("Barista terganggu!");
            }
        }
        System.out.println("--- Barista: Semua pesanan selesai dibuat ---");
    }
}