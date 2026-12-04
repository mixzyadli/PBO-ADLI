
import java.util.ArrayList;

public abstract class Hewan {
    private String nama;
    private String habitat;
    private int umur;
    private String jenisMangsa;

    protected static int totalPerburuan = 0;
    protected static int totalBerhasil = 0;
    protected static ArrayList<String> riwayat = new ArrayList<>();

    public Hewan(String nama, String habitat, int umur, String jenisMangsa) {
        this.nama = nama;
        this.habitat = habitat;
        this.umur = umur;
        this.jenisMangsa = jenisMangsa;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public String getJenisMangsa() {
        return jenisMangsa;
    }

    public void setJenisMangsa(String jenisMangsa) {
        this.jenisMangsa = jenisMangsa;
    }

    public void info() {
        System.out.println("Nama        : " + nama);
        System.out.println("Habitat     : " + habitat);
        System.out.println("Umur        : " + umur + " tahun");
        System.out.println("Jenis Mangsa: " + jenisMangsa);
    }

    public abstract void berburu();

    protected void catatHasil(boolean berhasil, String strategi) {
        totalPerburuan++;

        String hasil;

        if (berhasil) {
            hasil = "Berhasil";
            totalBerhasil++;
        } else {
            hasil = "Gagal";
        }

        String catatan = nama + " - " + strategi + " - " + hasil;
        riwayat.add(catatan);

        System.out.println("Strategi    : " + strategi);
        System.out.println("Hasil       : " + hasil);
        System.out.println("--------------------------------");
    }

    public static void tampilkanRiwayat() {
        System.out.println("\n===== RIWAYAT PERBURUAN =====");

        for (String catatan : riwayat) {
            System.out.println(catatan);
        }

        if (riwayat.isEmpty()) {
            System.out.println("Belum ada riwayat perburuan.");
        }
    }

    public static void tampilkanStatistik() {
        System.out.println("\n===== STATISTIK PERBURUAN =====");
        System.out.println("Total perburuan : " + totalPerburuan);
        System.out.println("Berhasil        : " + totalBerhasil);
        System.out.println("Gagal           : " + (totalPerburuan - totalBerhasil));
    }
}
