class Pelayan implements Runnable {
    private MejaPesanan meja;

    public Pelayan(MejaPesanan meja) {
        this.meja = meja;
    }

    @Override
    public void run() {
        for (int i = 0; i < 3; i++) {
            meja.ambilKopi();
            try {
                Thread.sleep(1500); // Pelayan butuh waktu mengantar ke meja pelanggan
            } catch (InterruptedException e) {
                System.out.println("Pelayan terganggu!");
            }
        }
        System.out.println("--- Pelayan: Semua kopi telah diantar ---");
    }
}