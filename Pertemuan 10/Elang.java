
public class Elang extends Hewan {

    public Elang(String nama, String habitat, int umur, String jenisMangsa) {
        super(nama, habitat, umur, jenisMangsa);
    }

    @Override
    public void berburu() {
        System.out.println("\n===== STRATEGI BERBURU ELANG =====");
        info();

        boolean berhasil = true;

        catatHasil(berhasil, "Menyambar mangsa dari udara");
    }
}
