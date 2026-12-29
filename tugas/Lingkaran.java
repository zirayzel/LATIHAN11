public class Lingkaran {
    private double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    public double getJariJari() {
        return jariJari;
    }

    public double luas() {
        return Math.PI * jariJari * jariJari;
    }

    public double keliling() {
        return 2 * Math.PI * jariJari;
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("NO. 2 - CLASS LINGKARAN");
        System.out.println("==================================================");

        Lingkaran l = new Lingkaran(7);
        System.out.printf("Jari-jari : %.2f%n", l.getJariJari());
        System.out.printf("Luas      : %.2f%n", l.luas());
        System.out.printf("Keliling  : %.2f%n", l.keliling());

        System.out.println("==================================================");
    }
}
