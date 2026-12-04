
public class Ular extends Hewan {

    public Ular(String nama, String habitat, int umur, String jenisMangsa) {
        super(nama, habitat, umur, jenisMangsa);
    }

    @Override
    public void berburu() {
        System.out.println("\n===== STRATEGI BERBURU ULAR =====");
        info();

        boolean berhasil = false;

        catatHasil(berhasil, "Mengendap lalu menyerang mangsa");
    }
}
