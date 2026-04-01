class MejaPesanan {
    private String namaKopi;
    private boolean tersedia = false;

    // Method untuk Barista menaruh kopi (Producer)
    public synchronized void taruhKopi(String kopi) {
        while (tersedia) { // Jika meja masih ada kopi, Barista menunggu
            try {
                wait();
            } catch (InterruptedException e) {}
        }
        this.namaKopi = kopi;
        this.tersedia = true;
        System.out.println("[Barista] Selesai membuat: " + kopi);
        notify(); // Membangunkan Pelayan
    }

    // Method untuk Pelayan mengambil kopi (Consumer)
    public synchronized void ambilKopi() {
        while (!tersedia) { // Jika meja kosong, Pelayan menunggu
            try { wait(); } catch (InterruptedException e) {}
        }
        System.out.println("[Pelayan] Mengambil " + namaKopi + " untuk pelanggan.");
        this.tersedia = false;
        notify(); // Membangunkan Barista bahwa meja sudah kosong
    }
}