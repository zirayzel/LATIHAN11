public class Kendaraan {
    private String merek;
    private String model;
    private int tahun;

    public Kendaraan(String merek, String model, int tahun) {
        this.merek = merek;
        this.model = model;
        this.tahun = tahun;
    }

    public int umur(int tahunIni) {
        return tahunIni - tahun;
    }

    @Override
    public String toString() {
        return "Kendaraan { merek='" + merek + "', model='" + model + "', tahun=" + tahun + " }";
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("NO. 6 - CLASS KENDARAAN");
        System.out.println("==================================================");

        int tahunIni = 2026;
        Kendaraan k1 = new Kendaraan("Toyota", "Avanza", 2020);
        Kendaraan k2 = new Kendaraan("Honda", "Beat", 2023);

        System.out.println(k1);
        System.out.println("Umur (" + tahunIni + ") : " + k1.umur(tahunIni) + " tahun");

        System.out.println("--------------------------------------------------");

        System.out.println(k2);
        System.out.println("Umur (" + tahunIni + ") : " + k2.umur(tahunIni) + " tahun");

        System.out.println("==================================================");
    }
}
