
public class Buku {
    String judul;
    String penulis;
    int tahunTerbit;

    Buku(String judul, String penulis, int tahunTerbit){
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    void tampilkaninfo(){
        System.out.println("====== DATA BUKU ======");
        System.out.println("Judul        : " + judul);
        System.out.println("Penulis      : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
        System.out.println();
    }

    public static void main(String[] args) {
        Buku buku1 = new Buku("Pemrograman Java", "Adli",2020);
        Buku buku2 = new Buku("Dasar Pemrograman", "Miksi", 2019);

        buku1.tampilkaninfo();
        buku2.tampilkaninfo();
    }
}