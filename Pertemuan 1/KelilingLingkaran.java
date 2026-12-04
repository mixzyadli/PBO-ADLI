public class KelilingLingkaran {
    static double hitungKeliling(double r) {
        return 2 * Math.PI * r;
    }

    public static void main(String[] args) {
        double r = 4; // nilai jari-jari
        double keliling = hitungKeliling(r);
        System.out.println("Jari-jari = " + r);
        System.out.println("Keliling Lingkaran = " + keliling);
    }
}
