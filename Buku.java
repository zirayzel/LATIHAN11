public class Buku {
    private String judul;
    private String penulis;
    private double harga;

    public Buku(String judul, String penulis, double harga) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
    }

    public void tampil() {
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
        System.out.printf("Harga   : Rp%,.0f%n", harga);
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("NO. 1 - CLASS BUKU");
        System.out.println("==================================================");

        Buku b1 = new Buku("Pemrograman Java", "Budi Raharjo", 85000);
        Buku b2 = new Buku("Algoritma & Struktur Data", "Rinaldi Munir", 120000);

        b1.tampil();
        System.out.println("--------------------------------------------------");
        b2.tampil();

        System.out.println("==================================================");
    }
}
