public class Mahasiswa {
    private String nim;
    private String nama;
    private double ipk;

    public Mahasiswa(String nim, String nama, double ipk) {
        this.nim = nim;
        this.nama = nama;
        setIpk(ipk);
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        if (Double.isNaN(ipk) || ipk < 0.0 || ipk > 4.0) {
            System.out.println("Ditolak: IPK " + ipk + " di luar rentang 0 sampai 4.");
            return;
        }
        this.ipk = ipk;
    }

    public void tampil() {
        System.out.println("NIM  : " + nim);
        System.out.println("Nama : " + nama);
        System.out.printf("IPK  : %.2f%n", ipk);
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("NO. 4 - CLASS MAHASISWA");
        System.out.println("==================================================");

        Mahasiswa m = new Mahasiswa("230101001", "Andi Pratama", 3.50);
        m.tampil();

        System.out.println("--------------------------------------------------");
        System.out.println("Percobaan setIpk(4.5):");
        m.setIpk(4.5);
        System.out.printf("IPK saat ini: %.2f%n", m.getIpk());

        System.out.println("Percobaan setIpk(-1.0):");
        m.setIpk(-1.0);
        System.out.printf("IPK saat ini: %.2f%n", m.getIpk());

        System.out.println("Percobaan setIpk(3.85):");
        m.setIpk(3.85);
        System.out.printf("IPK saat ini: %.2f%n", m.getIpk());

        System.out.println("==================================================");
    }
}
