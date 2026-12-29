public class Produk {
    private String nama;
    private double harga;
    private int stok;

    public Produk(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void kurangiStok(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Ditolak: jumlah pengurangan untuk " + nama + " harus lebih dari 0.");
            return;
        }
        if (jumlah > stok) {
            System.out.println("Ditolak: stok " + nama + " tidak cukup (sisa " + stok + ").");
            return;
        }
        stok -= jumlah;
        System.out.println("Stok " + nama + " dikurangi " + jumlah + ". Sisa stok: " + stok);
    }

    public void tampil() {
        System.out.printf("Produk: %-15s | Harga: Rp%,.0f | Stok: %d%n", nama, harga, stok);
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("NO. 5 - CLASS PRODUK");
        System.out.println("==================================================");

        Produk[] daftarProduk = new Produk[3];
        daftarProduk[0] = new Produk("Keyboard", 250000, 10);
        daftarProduk[1] = new Produk("Mouse", 120000, 15);
        daftarProduk[2] = new Produk("Monitor", 1500000, 5);

        System.out.println("Daftar Produk Awal:");
        for (int i = 0; i < daftarProduk.length; i++) {
            daftarProduk[i].tampil();
        }

        System.out.println("--------------------------------------------------");
        daftarProduk[0].kurangiStok(3);
        daftarProduk[1].kurangiStok(5);
        daftarProduk[2].kurangiStok(8);

        System.out.println("--------------------------------------------------");
        System.out.println("Daftar Produk Setelah Transaksi:");
        for (int i = 0; i < daftarProduk.length; i++) {
            daftarProduk[i].tampil();
        }

        System.out.println("==================================================");
    }
}
