public class BurungHantu extends Hewan {

    public BurungHantu(String nama, String habitat, int umur, String jenisMangsa) {
        super(nama, habitat, umur, jenisMangsa);
    }

    @Override
    public void berburu() {
        System.out.println("\n===== STRATEGI BERBURU BURUNG HANTU =====");
        info();

        boolean berhasil = true;

        catatHasil(berhasil, "Mencari mangsa pada malam hari");
    }
}
