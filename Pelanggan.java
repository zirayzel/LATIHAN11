public class Pelanggan {
    private String id;
    private String nama;
    private static int jumlahObjek = 0;

    public Pelanggan(String id, String nama) {
        this.id = id;
        this.nama = nama;
        jumlahObjek++;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public static int getJumlahObjek() {
        return jumlahObjek;
    }

    public void tampil() {
        System.out.println("ID: " + id + " | Nama: " + nama);
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("NO. 7 - CLASS PELANGGAN");
        System.out.println("==================================================");

        System.out.println("Jumlah objek awal  : " + Pelanggan.getJumlahObjek());
        System.out.println("--------------------------------------------------");

        Pelanggan p1 = new Pelanggan("PLG-01", "Siti Rahma");
        Pelanggan p2 = new Pelanggan("PLG-02", "Budi Santoso");
        Pelanggan p3 = new Pelanggan("PLG-03", "Dewi Lestari");

        p1.tampil();
        p2.tampil();
        p3.tampil();

        System.out.println("--------------------------------------------------");
        System.out.println("Jumlah objek akhir : " + Pelanggan.getJumlahObjek());

        System.out.println("==================================================");
    }
}
