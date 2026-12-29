public class PersegiPanjang {
    private double p;
    private double l;

    public PersegiPanjang(double p, double l) {
        this.p = p;
        this.l = l;
    }

    public double getP() {
        return p;
    }

    public double getL() {
        return l;
    }

    public double luas() {
        return p * l;
    }

    public double keliling() {
        return 2 * (p + l);
    }

    public boolean persegi() {
        return p == l;
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("NO. 3 - CLASS PERSEGI PANJANG");
        System.out.println("==================================================");

        PersegiPanjang pp1 = new PersegiPanjang(8, 5);
        System.out.println("Ukuran    : p = " + pp1.getP() + ", l = " + pp1.getL());
        System.out.println("Luas      : " + pp1.luas());
        System.out.println("Keliling  : " + pp1.keliling());
        System.out.println("Persegi?  : " + pp1.persegi());

        System.out.println("--------------------------------------------------");

        PersegiPanjang pp2 = new PersegiPanjang(6, 6);
        System.out.println("Ukuran    : p = " + pp2.getP() + ", l = " + pp2.getL());
        System.out.println("Luas      : " + pp2.luas());
        System.out.println("Keliling  : " + pp2.keliling());
        System.out.println("Persegi?  : " + pp2.persegi());

        System.out.println("==================================================");
    }
}
